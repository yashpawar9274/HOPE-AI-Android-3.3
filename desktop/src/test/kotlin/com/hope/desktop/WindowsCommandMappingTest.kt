package com.hope.desktop

import com.hope.desktop.platform.DesktopIncomingCommand
import com.hope.shared.device.DeviceAction
import org.json.JSONObject
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class WindowsCommandMappingTest {
    @Test
    fun mapsOnlySupportedWindowsActions() {
        assertEquals(
            DeviceAction.OpenPermittedApp("notepad"),
            parseWindowsAction(command("open_permitted_app", """{"appId":"notepad"}"""))
        )
        assertEquals(
            DeviceAction.FindPermittedFiles("documents", "report"),
            parseWindowsAction(
                command(
                    "find_permitted_files",
                    """{"rootId":"documents","query":"report"}"""
                )
            )
        )
        assertEquals(
            DeviceAction.LockDesktop,
            parseWindowsAction(command("lock_desktop", "{}"))
        )
    }

    @Test
    fun rejectsUnknownActionTypes() {
        assertNull(parseWindowsAction(command("run_shell", """{"command":"whoami"}""")))
    }

    private fun command(type: String, args: String) = DesktopIncomingCommand(
        commandId = "9c12db08-7833-4f4a-9c2a-a5f616e84018",
        sourceDeviceId = "0b27a9dd-32d2-46c2-9dd4-6f7aee99dc5a",
        idempotencyKey = "f91800e4-c6b3-41ca-9940-982b84000441",
        type = type,
        args = JSONObject(args),
        createdAtEpochMillis = 1_000,
        expiresAtEpochMillis = 20_000
    )
}
