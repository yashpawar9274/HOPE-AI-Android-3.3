package com.jarvis.assistant.util

import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.IOException
import java.net.URI
import java.net.URLEncoder
import java.net.URLDecoder
import java.util.concurrent.TimeUnit
import java.util.regex.Pattern

data class WebResearchSource(
    val title: String,
    val url: String,
    val snippet: String
)

data class WebResearchResult(
    val query: String,
    val sources: List<WebResearchSource>,
    val error: String? = null
) {
    val success: Boolean
        get() = sources.isNotEmpty()

    fun asText(): String = if (success) {
        buildString {
            appendLine("Live web research results for \"$query\":")
            sources.forEachIndexed { index, source ->
                appendLine("${index + 1}. ${source.title}")
                if (source.snippet.isNotBlank()) appendLine(source.snippet)
                appendLine("Source: ${source.url}")
                appendLine()
            }
        }.trim()
    } else {
        error ?: "No live search results were returned for \"$query\"."
    }
}

object BuiltInChromeEngine {

    private const val TAG = "BuiltInChromeEngine"
    private const val USER_AGENT =
        "Mozilla/5.0 (Linux; Android 14; Mobile) AppleWebKit/537.36 " +
            "(KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36"

    private val httpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .callTimeout(25, TimeUnit.SECONDS)
            .followRedirects(true)
            .build()
    }

    suspend fun searchAndExtract(query: String): WebResearchResult = withContext(Dispatchers.IO) {
        val cleanQuery = query.trim().take(MAX_QUERY_LENGTH)
        if (cleanQuery.isBlank()) {
            return@withContext WebResearchResult(query, emptyList(), "A search query is required.")
        }

        val encodedQuery = URLEncoder.encode(cleanQuery, Charsets.UTF_8.name())
        val duckDuckGoUrl = "https://html.duckduckgo.com/html/?q=$encodedQuery"
        val duckDuckGoResults = try {
            fetch(duckDuckGoUrl, "en-US,en;q=0.9").let(::parseDuckDuckGoHtml)
        } catch (error: IOException) {
            Log.w(TAG, "DuckDuckGo search failed; trying the alternate search provider.", error)
            emptyList()
        }
        if (duckDuckGoResults.isNotEmpty()) {
            return@withContext WebResearchResult(cleanQuery, duckDuckGoResults)
        }

        val googleUrl = "https://www.google.com/search?q=$encodedQuery&hl=en"
        try {
            val googleResults = fetch(googleUrl, "en-US,en;q=0.9").let(::parseGoogleHtml)
            if (googleResults.isNotEmpty()) {
                WebResearchResult(cleanQuery, googleResults)
            } else {
                WebResearchResult(
                    cleanQuery,
                    emptyList(),
                    "Live search providers returned no readable, source-linked results."
                )
            }
        } catch (error: IOException) {
            Log.e(TAG, "Both live web search providers failed.", error)
            WebResearchResult(
                cleanQuery,
                emptyList(),
                "Live web research is temporarily unavailable. Check the internet connection and try again."
            )
        }
    }

    private fun fetch(url: String, language: String): String {
        val request = Request.Builder()
            .url(url)
            .header("User-Agent", USER_AGENT)
            .header("Accept-Language", language)
            .build()
        return httpClient.newCall(request).execute().use { response ->
            if (!response.isSuccessful) {
                throw IOException("Search provider returned HTTP ${response.code}.")
            }
            response.body?.string()
                ?.takeIf(String::isNotBlank)
                ?: throw IOException("Search provider returned an empty page.")
        }
    }

    internal fun parseDuckDuckGoHtml(html: String): List<WebResearchSource> {
        val links = RESULT_LINK_PATTERN.matcher(html)
        val snippets = RESULT_SNIPPET_PATTERN.matcher(html)
        val result = mutableListOf<WebResearchSource>()
        while (links.find() && result.size < MAX_RESULTS) {
            val openingTag = links.group() ?: continue
            val href = HREF_PATTERN.matcher(openingTag)
            if (!href.find()) continue
            val rawUrl = href.group(1) ?: continue
            val closingTag = html.indexOf("</a>", links.end(), ignoreCase = true)
            if (closingTag < 0) continue
            val title = cleanHtml(html.substring(links.end(), closingTag))
            val url = normalizeResultUrl(decodeHtml(rawUrl)) ?: continue
            if (title.isBlank()) continue
            val snippet = if (snippets.find()) cleanHtml(snippets.group(1) ?: "") else ""
            result += WebResearchSource(title, url, snippet)
        }
        return result.distinctBy(WebResearchSource::url)
    }

    internal fun parseGoogleHtml(html: String): List<WebResearchSource> {
        val links = GOOGLE_RESULT_LINK_PATTERN.matcher(html)
        val result = mutableListOf<WebResearchSource>()
        while (links.find() && result.size < MAX_RESULTS) {
            val rawUrl = links.group(1) ?: continue
            val rawTitle = links.group(2) ?: continue
            val url = normalizeResultUrl(decodeHtml(rawUrl)) ?: continue
            val title = cleanHtml(rawTitle)
            if (title.isNotBlank()) result += WebResearchSource(title, url, "")
        }
        return result.distinctBy(WebResearchSource::url)
    }

    private fun normalizeResultUrl(rawUrl: String): String? {
        val parsed = runCatching {
            when {
                rawUrl.startsWith("//") -> URI("https:$rawUrl")
                rawUrl.startsWith("/") -> URI("https://www.google.com$rawUrl")
                else -> URI(rawUrl)
            }
        }.getOrNull() ?: return null
        val resolved = when {
            parsed.host.equals("duckduckgo.com", ignoreCase = true) && parsed.path == "/l/" ->
                queryParameter(parsed.rawQuery, "uddg")
            parsed.host.equals("www.google.com", ignoreCase = true) && parsed.path == "/url" ->
                queryParameter(parsed.rawQuery, "q") ?: queryParameter(parsed.rawQuery, "url")
            else -> parsed.toASCIIString()
        } ?: return null
        val target = runCatching { URI(resolved) }.getOrNull() ?: return null
        if (target.scheme !in setOf("http", "https") || target.host.isNullOrBlank()) return null
        if (target.host.equals("html.duckduckgo.com", true) ||
            target.host.equals("www.google.com", true)
        ) return null
        return target.toASCIIString()
    }

    private fun queryParameter(query: String?, name: String): String? =
        query?.split('&')
            ?.firstOrNull { it.substringBefore('=') == name }
            ?.substringAfter('=', "")
            ?.let { runCatching { URLDecoder.decode(it, Charsets.UTF_8.name()) }.getOrNull() }

    private fun cleanHtml(value: String): String = decodeHtml(value)
        .replace(Regex("<[^>]*>"), " ")
        .replace(Regex("\\s+"), " ")
        .trim()

    private fun decodeHtml(value: String): String = value
        .replace("&amp;", "&", ignoreCase = true)
        .replace("&lt;", "<", ignoreCase = true)
        .replace("&gt;", ">", ignoreCase = true)
        .replace("&quot;", "\"", ignoreCase = true)
        .replace("&#39;", "'", ignoreCase = true)
        .replace("&nbsp;", " ", ignoreCase = true)
        .replace("&#x27;", "'", ignoreCase = true)

    private const val MAX_QUERY_LENGTH = 500
    private const val MAX_RESULTS = 5
    private val RESULT_LINK_PATTERN = Pattern.compile(
        "<a\\b(?=[^>]*\\bclass\\s*=\\s*[\"'][^\"']*\\bresult__a\\b[^\"']*[\"'])[^>]*>",
        Pattern.CASE_INSENSITIVE or Pattern.DOTALL
    )
    private val RESULT_SNIPPET_PATTERN = Pattern.compile(
        "<(?:a|div|span)[^>]*class=[\"'][^\"']*result__snippet[^\"']*[\"'][^>]*>(.*?)</(?:a|div|span)>",
        Pattern.CASE_INSENSITIVE or Pattern.DOTALL
    )
    private val HREF_PATTERN = Pattern.compile(
        "\\bhref\\s*=\\s*[\"']([^\"']+)[\"']",
        Pattern.CASE_INSENSITIVE
    )
    private val GOOGLE_RESULT_LINK_PATTERN = Pattern.compile(
        "<a\\b[^>]*href=[\"'](https?://[^\"']+|/url\\?[^\"']+)[\"'][^>]*>\\s*<h3[^>]*>(.*?)</h3>\\s*</a>",
        Pattern.CASE_INSENSITIVE or Pattern.DOTALL
    )
}
