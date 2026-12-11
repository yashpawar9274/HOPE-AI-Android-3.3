package com.jarvis.assistant.ai

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CapabilityRegistryTest {
    @Test
    fun liveResearchIsRegisteredAndExecutable() {
        assertEquals(CapabilityStatus.AVAILABLE, CapabilityRegistry.getCapabilityStatus("live_web_research"))
        val result = CapabilityRegistry.executeCapability(
            "live_web_research",
            "search",
            executor = { CapabilityExecutionResult(true, it, "sources returned", true) }
        )
        assertTrue(result.success)
        assertTrue(result.verified)
        assertEquals("search", result.action)
    }

    @Test
    fun calendarAndFileAnalysisExposeTheirRealRuntimeRequirements() {
        assertEquals(
            listOf(
                "list_calendar_events",
                "list_device_calendars",
                "create_calendar_event",
                "update_calendar_event",
                "delete_calendar_event"
            ),
            CapabilityRegistry.getCapabilityDescriptor("calendar_service")?.supportedActions
        )
        assertEquals(
            listOf("select_file", "analyze"),
            CapabilityRegistry.getCapabilityDescriptor("general_file_analysis")?.supportedActions
        )
        assertTrue(CapabilityRegistry.promptGuidance().contains("confirm sending its contents to Gemini"))
    }

    @Test
    fun registrationAndRevocationUseStructuredState() {
        val id = "test-capability-${System.currentTimeMillis()}"
        CapabilityRegistry.registerCapability(
            CapabilityDescriptor(
                id = id,
                availability = CapabilityAvailability.INTEGRATED,
                requirements = "test",
                limitation = "test only",
                capabilityName = "Test",
                supportedActions = listOf("verified_action")
            )
        )
        CapabilityRegistry.setCapabilityStatus(id, CapabilityStatus.AVAILABLE)
        val success = CapabilityRegistry.executeCapability(
            id,
            "verified_action"
        ) { CapabilityExecutionResult(true, it, "verified", true) }
        assertTrue(CapabilityRegistry.verifyCapabilityResult(success))
        CapabilityRegistry.revokeCapability(id)
        assertEquals(CapabilityStatus.PERMISSION_REQUIRED, CapabilityRegistry.getCapabilityStatus(id))
    }
}
