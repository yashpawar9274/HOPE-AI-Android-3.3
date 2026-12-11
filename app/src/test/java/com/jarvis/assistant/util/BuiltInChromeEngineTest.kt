package com.jarvis.assistant.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BuiltInChromeEngineTest {
    @Test
    fun duckDuckGoResultsIncludeDecodedSourceLinksAndSnippets() {
        val html = """
            <div class="result">
              <a class="result__a" href="https://duckduckgo.com/l/?uddg=https%3A%2F%2Fexample.com%2Fnews">
                Example &amp; News
              </a>
              <a class="result__snippet">Current details &amp; context.</a>
            </div>
        """.trimIndent()

        val source = BuiltInChromeEngine.parseDuckDuckGoHtml(html).single()

        assertEquals("Example & News", source.title)
        assertEquals("https://example.com/news", source.url)
        assertEquals("Current details & context.", source.snippet)
    }

    @Test
    fun searchParserRejectsNonHttpResultDestinations() {
        val html = """
            <a class="result__a" href="javascript:alert(1)">Unsafe</a>
            <a class="result__a" href="https://duckduckgo.com/l/?uddg=https%3A%2F%2Fexample.org%2Fsafe">Safe</a>
        """.trimIndent()

        val sources = BuiltInChromeEngine.parseDuckDuckGoHtml(html)

        assertEquals(1, sources.size)
        assertTrue(sources.single().url.startsWith("https://"))
    }

    @Test
    fun protocolRelativeDuckDuckGoRedirectIsResolvedToItsSource() {
        val html = """<a class="result__a" href="//duckduckgo.com/l/?uddg=https%3A%2F%2Fexample.net%2Fstory">Story</a>"""

        val source = BuiltInChromeEngine.parseDuckDuckGoHtml(html).single()

        assertEquals("https://example.net/story", source.url)
    }

    @Test
    fun googleFallbackProvidesSourceLinks() {
        val html = """<a href="https://example.com/report"><h3>Report title</h3></a>"""

        val source = BuiltInChromeEngine.parseGoogleHtml(html).single()

        assertEquals("Report title", source.title)
        assertEquals("https://example.com/report", source.url)
    }
}
