package com.jarvis.assistant.ai

import android.content.Context
import com.jarvis.assistant.calendar.CalendarManager

enum class CapabilityAvailability {
    INTEGRATED,
    REQUIRES_RUNTIME_CHECK,
    UNAVAILABLE
}

enum class CapabilityStatus {
    AVAILABLE,
    PERMISSION_REQUIRED,
    ACCOUNT_NOT_CONNECTED,
    INTEGRATION_REQUIRED,
    UNSUPPORTED,
    TEMPORARILY_UNAVAILABLE
}

data class CapabilityDescriptor(
    val id: String,
    val availability: CapabilityAvailability,
    val requirements: String,
    val limitation: String,
    val capabilityName: String = id,
    val provider: String = "HOPE",
    val requiredPermissions: List<String> = emptyList(),
    val requiredAccountConnection: Boolean = false,
    val implementationStatus: CapabilityStatus = when (availability) {
        CapabilityAvailability.INTEGRATED -> CapabilityStatus.AVAILABLE
        CapabilityAvailability.REQUIRES_RUNTIME_CHECK -> CapabilityStatus.INTEGRATION_REQUIRED
        CapabilityAvailability.UNAVAILABLE -> CapabilityStatus.UNSUPPORTED
    },
    val supportedActions: List<String> = emptyList(),
    val lastHealthCheck: Long? = null,
    val errorDetails: String? = null
)

data class CapabilityExecutionResult(
    val success: Boolean,
    val action: String,
    val message: String,
    val verified: Boolean,
    val evidence: Map<String, String> = emptyMap()
)

object CapabilityRegistry {
    private val registered = linkedMapOf<String, CapabilityDescriptor>()
    private val statuses = linkedMapOf<String, CapabilityStatus>()
    private val authorizationCallbacks = linkedMapOf<String, () -> Unit>()

    val capabilities: List<CapabilityDescriptor>
        get() = registered.values.toList()

    init {
        listOf(
        CapabilityDescriptor(
            "gemini_live_conversation",
            CapabilityAvailability.REQUIRES_RUNTIME_CHECK,
            "Gemini API key, network, microphone permission, and accepted Live model/session setup",
            "A configured voice name does not guarantee a session will connect.",
            "Gemini Live Conversation",
            "Google Gemini",
            listOf("android.permission.RECORD_AUDIO", "INTERNET"),
            supportedActions = listOf("start_voice_session", "send_audio", "interrupt", "stop")
        ),
        CapabilityDescriptor(
            "text_generation",
            CapabilityAvailability.REQUIRES_RUNTIME_CHECK,
            "An available configured AI engine; online mode also requires a valid key and network",
            "Automatic mode may use the local model when online generation is unavailable.",
            "Text Generation",
            "Gemini or Gemma",
            supportedActions = listOf("generate_text", "generate_with_image")
        ),
        CapabilityDescriptor(
            "voice_input_and_output",
            CapabilityAvailability.REQUIRES_RUNTIME_CHECK,
            "Android microphone permission and a working Gemini Live audio session",
            "Gemini audio is produced by the connected Live session; there is no separate Gemini voice-preview flow.",
            "Voice Input and Output",
            "HOPE / Gemini",
            listOf("android.permission.RECORD_AUDIO"),
            supportedActions = listOf("listen", "speak", "interrupt")
        ),
        CapabilityDescriptor(
            "android_screen_automation",
            CapabilityAvailability.REQUIRES_RUNTIME_CHECK,
            "Enabled Android Accessibility service and any required user-authorized screen access",
            "Actions must use the existing task execution and verification path.",
            "Android Screen Automation",
            "Android Accessibility",
            listOf("android.permission.BIND_ACCESSIBILITY_SERVICE"),
            supportedActions = listOf("observe", "tap", "type", "scroll", "verify")
        ),
        CapabilityDescriptor(
            "conversation_memory",
            CapabilityAvailability.INTEGRATED,
            "Saved app conversation or memory context",
            "Only available saved context can be used; it may be incomplete or outdated.",
            "Conversation Memory",
            "Local Room / Supabase",
            supportedActions = listOf("remember", "search", "correct", "delete")
        ),
        CapabilityDescriptor(
            "spotify_media_control",
            CapabilityAvailability.REQUIRES_RUNTIME_CHECK,
            "Spotify installed and Android can deliver or verify a supported media action",
            "Playback verification is not claimed until an observable media state is available.",
            "Spotify Media Control",
            "Android MediaButton / Spotify app",
            supportedActions = listOf("open", "play_pause", "next", "previous", "stop", "volume_up", "volume_down")
        ),
        CapabilityDescriptor(
            "notification_intelligence",
            CapabilityAvailability.REQUIRES_RUNTIME_CHECK,
            "Android Notification Access and the user-selected apps",
            "Only delivered notifications are read locally; no private content is uploaded by this feature.",
            "Notification Intelligence",
            "Android NotificationListener",
            listOf("android.permission.BIND_NOTIFICATION_LISTENER_SERVICE"),
            supportedActions = listOf("announce", "categorize", "summarize", "direct_query_alert")
        ),
        CapabilityDescriptor(
            "battery_health",
            CapabilityAvailability.REQUIRES_RUNTIME_CHECK,
            "Android PowerManager and system settings access",
            "The app reports status and opens settings; it does not claim to change protected settings.",
            "Battery Health and Background Reliability",
            "Android PowerManager",
            supportedActions = listOf("check_status", "open_battery_settings", "open_permission_settings")
        ),
        CapabilityDescriptor(
            "live_web_research",
            CapabilityAvailability.INTEGRATED,
            "Network access and an available public web search provider",
            "Background search returns live source snippets and links; availability depends on the network and provider response.",
            "Live Web Research",
            "HOPE background web search",
            supportedActions = listOf("search")
        ),
        CapabilityDescriptor(
            "calendar_service",
            CapabilityAvailability.REQUIRES_RUNTIME_CHECK,
            "Android Calendar read permission for event searches; write permission for calendar changes",
            "Reads and writes use visible device calendars. Write actions check conflicts and require explicit confirmation for destructive or conflicting changes.",
            "Calendar Service",
            "Android Calendar",
            listOf("android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"),
            supportedActions = listOf(
                "list_calendar_events",
                "list_device_calendars",
                "create_calendar_event",
                "update_calendar_event",
                "delete_calendar_event"
            )
        ),
        CapabilityDescriptor(
            "general_file_analysis",
            CapabilityAvailability.REQUIRES_RUNTIME_CHECK,
            "User-selected PDF, text, source, CSV, JSON, XML, HTML, or JPEG/PNG/WebP file and a configured Gemini API key",
            "Files are read only after selection and sent to Gemini only after the user confirms. File contents are not saved by this feature.",
            "General File Analysis",
            "Android Storage Access Framework / Gemini",
            supportedActions = listOf("select_file", "analyze")
        )
        ).forEach { registerCapability(it) }
    }

    fun refreshCalendarStatus(context: Context) {
        val calendarManager = CalendarManager(context)
        setCapabilityStatus(
            "calendar_service",
            if (calendarManager.hasReadPermission()) CapabilityStatus.AVAILABLE
            else CapabilityStatus.PERMISSION_REQUIRED,
            if (calendarManager.hasReadPermission()) null
            else "Grant Calendar read access in HOPE Settings > Time Manager. Calendar write access is checked separately for changes."
        )
    }

    fun refreshFileAnalysisStatus(geminiApiKeyConfigured: Boolean) {
        setCapabilityStatus(
            "general_file_analysis",
            if (geminiApiKeyConfigured) CapabilityStatus.AVAILABLE
            else CapabilityStatus.INTEGRATION_REQUIRED,
            if (geminiApiKeyConfigured) null else "Configure the Gemini API key in HOPE Settings before analyzing files."
        )
    }

    fun registerCapability(descriptor: CapabilityDescriptor) {
        registered[descriptor.id] = descriptor
        statuses[descriptor.id] = descriptor.implementationStatus
    }

    fun getCapabilityStatus(id: String): CapabilityStatus =
        statuses[id] ?: CapabilityStatus.UNSUPPORTED

    fun getCapabilityDescriptor(id: String): CapabilityDescriptor? =
        registered[id]?.copy(
            implementationStatus = statuses[id] ?: registered[id]!!.implementationStatus,
            lastHealthCheck = System.currentTimeMillis()
        )

    fun checkCapabilityPermission(id: String): Boolean =
        statuses[id] == CapabilityStatus.AVAILABLE

    fun setCapabilityStatus(id: String, status: CapabilityStatus, errorDetails: String? = null) {
        if (registered.containsKey(id)) {
            statuses[id] = status
            registered[id] = registered[id]!!.copy(
                implementationStatus = status,
                lastHealthCheck = System.currentTimeMillis(),
                errorDetails = errorDetails
            )
        }
    }

    fun requestCapabilityAuthorization(id: String, authorizationRequest: () -> Unit) {
        if (!registered.containsKey(id)) {
            throw IllegalArgumentException("Unknown capability: $id")
        }
        authorizationCallbacks[id] = authorizationRequest
        authorizationRequest()
    }

    fun executeCapability(
        id: String,
        action: String,
        executor: (String) -> CapabilityExecutionResult
    ): CapabilityExecutionResult {
        val descriptor = registered[id] ?: return CapabilityExecutionResult(
            false, action, "Unknown capability: $id", false, mapOf("reason" to "UNSUPPORTED")
        )
        val status = statuses[id] ?: descriptor.implementationStatus
        if (status != CapabilityStatus.AVAILABLE) {
            return CapabilityExecutionResult(
                false,
                action,
                "Capability is not available: $status",
                false,
                mapOf("capability_status" to status.name)
            )
        }
        if (action !in descriptor.supportedActions) {
            return CapabilityExecutionResult(
                false,
                action,
                "Action is not registered for ${descriptor.capabilityName}.",
                false,
                mapOf("registered_actions" to descriptor.supportedActions.joinToString())
            )
        }
        val result = executor(action)
        verifyCapabilityResult(result)
        return result
    }

    fun verifyCapabilityResult(result: CapabilityExecutionResult): Boolean =
        result.success && result.verified

    fun revokeCapability(id: String) {
        authorizationCallbacks.remove(id)
        setCapabilityStatus(id, CapabilityStatus.PERMISSION_REQUIRED, "Authorization revoked.")
    }

    fun availableCapabilities(): List<CapabilityDescriptor> =
        registered.values.filter { statuses[it.id] == CapabilityStatus.AVAILABLE }

    fun promptGuidance(): String = """
[CAPABILITY HONESTY]
${capabilities.joinToString("\n") {
        "- ${it.id}: ${it.implementationStatus}. Requirements: ${it.requirements}. ${it.limitation}"
    }}
- Web research uses the live background search tool and must cite returned source links.
- Calendar reads require Calendar read permission; calendar writes also require write permission and applicable user confirmation.
- File analysis requires the user to select a supported file and confirm sending its contents to Gemini.
- Check runtime requirements before claiming availability. A persona profile does not add tools, permissions, or model capabilities.
""".trimIndent()
}
