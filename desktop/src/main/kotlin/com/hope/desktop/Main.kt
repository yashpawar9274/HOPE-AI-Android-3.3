package com.hope.desktop

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.AlertDialog
import androidx.compose.material.Button
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedButton
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.material.darkColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.window.Tray
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.hope.desktop.platform.DesktopDeviceClient
import com.hope.desktop.platform.DesktopIncomingCommand
import com.hope.desktop.platform.DesktopPairedDevice
import com.hope.desktop.platform.WindowsActionAdapter
import com.hope.desktop.platform.WindowsConfirmation
import com.hope.desktop.platform.WindowsNativeActionPort
import com.hope.shared.device.CommandStatus
import com.hope.shared.device.DeviceAction
import com.hope.shared.device.DeviceCommand
import com.hope.shared.device.DeviceCommandPolicy
import com.hope.shared.persona.PersonaCatalog
import com.hope.shared.persona.PersonaId
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.util.UUID

private enum class DashboardSection(val title: String) {
    HOME("Dashboard"),
    CONVERSATION("Talk"),
    PERSONAS("Personas"),
    MEMORY("Memory"),
    TASKS("Tasks"),
    DEVICES("Devices"),
    NOTIFICATIONS("Notifications"),
    SETTINGS("Settings & permissions")
}

private val backgroundColor = Color(0xFF10131A)
private val panelColor = Color(0xFF1A202B)
private val accentColor = Color(0xFF78DCE8)
private val mutedColor = Color(0xFFA8B0BF)

fun main() = application {
    var dashboardVisible by remember { mutableStateOf(true) }
    var orbVisible by remember { mutableStateOf(true) }
    var selectedPersona by remember { mutableStateOf(PersonaId.HOPE) }
    var selectedSection by remember { mutableStateOf(DashboardSection.HOME) }
    var integrationStatus by remember {
        mutableStateOf("Set the desktop backend configuration, then pair this device.")
    }
    val deviceClient = remember { DesktopDeviceClient() }
    val nativeActionPort = remember { WindowsNativeActionPort() }
    val orbIcon = rememberVectorPainter(hopeOrbVector())
    val orbWindowState = rememberWindowState(
        width = 112.dp,
        height = 112.dp,
        position = WindowPosition(180.dp, 180.dp)
    )

    LaunchedEffect(deviceClient) {
        if (!deviceClient.isConfigured()) {
            integrationStatus = "Configure HOPE_SUPABASE_URL and HOPE_SUPABASE_PUBLISHABLE_KEY."
        } else {
            try {
                integrationStatus = if (deviceClient.loadExistingSession()) {
                    "Windows device session is active."
                } else {
                    "Pair this Windows device from Settings → Paired devices in HOPE on Android."
                }
            } catch (error: Exception) {
                integrationStatus = "Device session could not be restored: ${error.message ?: "unknown error"}"
            }
        }
    }

    if (dashboardVisible) {
        Window(
            onCloseRequest = { dashboardVisible = false },
            title = "HOPE AI",
            state = rememberWindowState(width = 1120.dp, height = 760.dp)
        ) {
            MaterialTheme(colors = darkColors(
                primary = accentColor,
                background = backgroundColor,
                surface = panelColor,
                onPrimary = backgroundColor,
                onBackground = Color.White,
                onSurface = Color.White
            )) {
                Dashboard(
                    section = selectedSection,
                    onSectionChange = { selectedSection = it },
                    selectedPersona = selectedPersona,
                    onPersonaChange = { selectedPersona = it },
                    onShowOrb = { orbVisible = true },
                    deviceClient = deviceClient,
                    nativeActionPort = nativeActionPort,
                    integrationStatus = integrationStatus,
                    onIntegrationStatus = { integrationStatus = it }
                )
            }
        }
    }

    if (orbVisible) {
        Window(
            onCloseRequest = { orbVisible = false },
            title = "HOPE Orb",
            alwaysOnTop = true,
            undecorated = true,
            transparent = true,
            resizable = false,
            state = orbWindowState
        ) {
            MaterialTheme(colors = darkColors(primary = accentColor, background = Color.Transparent)) {
                FloatingOrb(orbWindowState, selectedPersona) {
                    dashboardVisible = true
                }
            }
        }
    }

    Tray(
        icon = orbIcon,
        tooltip = "HOPE AI",
        menu = {
            Item("Open dashboard", onClick = { dashboardVisible = true })
            Item(
                if (orbVisible) "Hide floating orb" else "Show floating orb",
                onClick = { orbVisible = !orbVisible }
            )
            Item("Exit HOPE AI", onClick = { exitApplication() })
        }
    )
}

@Composable
private fun FloatingOrb(
    windowState: WindowState,
    selectedPersona: PersonaId,
    onClick: () -> Unit
) {
    val density = LocalDensity.current
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Transparent)
            .pointerInput(windowState.position) {
                detectDragGestures { change, dragAmount ->
                    change.consume()
                    val deltaX = with(density) { dragAmount.x.toDp() }
                    val deltaY = with(density) { dragAmount.y.toDp() }
                    val position = windowState.position
                    windowState.position = WindowPosition(position.x + deltaX, position.y + deltaY)
                }
            },
        contentAlignment = Alignment.Center
    ) {
        Button(
            onClick = onClick,
            modifier = Modifier.size(82.dp),
            shape = CircleShape
        ) {
            Text(selectedPersona.name, fontSize = 13.sp)
        }
    }
}

@Composable
private fun Dashboard(
    section: DashboardSection,
    onSectionChange: (DashboardSection) -> Unit,
    selectedPersona: PersonaId,
    onPersonaChange: (PersonaId) -> Unit,
    onShowOrb: () -> Unit,
    deviceClient: DesktopDeviceClient,
    nativeActionPort: WindowsNativeActionPort,
    integrationStatus: String,
    onIntegrationStatus: (String) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxSize().background(backgroundColor),
        horizontalArrangement = Arrangement.spacedBy(0.dp)
    ) {
        Column(
            modifier = Modifier.width(230.dp).fillMaxSize().background(panelColor).padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("HOPE AI", fontSize = 24.sp, color = accentColor)
            Text(integrationStatus, color = mutedColor, fontSize = 11.sp)
            Spacer(Modifier.height(12.dp))
            DashboardSection.entries.forEach { destination ->
                OutlinedButton(
                    onClick = { onSectionChange(destination) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        if (destination == section) "•  ${destination.title}" else destination.title,
                        color = if (destination == section) accentColor else Color.White
                    )
                }
            }
            Spacer(Modifier.weight(1f))
            OutlinedButton(onClick = onShowOrb, modifier = Modifier.fillMaxWidth()) {
                Text("Show floating orb")
            }
            Text("Desktop foundation · integrations pending", color = mutedColor, fontSize = 11.sp)
        }

        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(28.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Text(section.title, fontSize = 30.sp)
            when (section) {
                DashboardSection.HOME -> HomeDashboard(selectedPersona, deviceClient, integrationStatus)
                DashboardSection.CONVERSATION -> ConversationPanel(
                    selectedPersona,
                    deviceClient,
                    integrationStatus,
                    onIntegrationStatus
                )
                DashboardSection.PERSONAS -> PersonaPanel(selectedPersona, onPersonaChange)
                DashboardSection.MEMORY -> MemoryPanel(deviceClient, integrationStatus, onIntegrationStatus)
                DashboardSection.TASKS -> StatusPanel(
                    "Task synchronization is not connected yet.",
                    "You can send an explicitly approved task to an Android device from Paired Devices. Direct cross-device task reconciliation still needs a versioned cloud task store."
                )
                DashboardSection.DEVICES -> DevicePanel(
                    deviceClient,
                    nativeActionPort,
                    integrationStatus,
                    onIntegrationStatus
                )
                DashboardSection.NOTIFICATIONS -> StatusPanel(
                    "Desktop notification center is not connected.",
                    "Device command completion and text responses are shown here; Windows toast notifications are not yet enabled."
                )
                DashboardSection.SETTINGS -> StatusPanel(
                    "Backend configuration and device permissions",
                    "$integrationStatus\nPublic client settings come from HOPE_SUPABASE_URL and HOPE_SUPABASE_PUBLISHABLE_KEY. Device refresh credentials are protected with Windows DPAPI. No Gemini API key or Supabase service-role key is stored here."
                )
            }
        }
    }
}

@Composable
private fun HomeDashboard(
    selectedPersona: PersonaId,
    deviceClient: DesktopDeviceClient,
    integrationStatus: String
) {
    Text("Active persona: ${PersonaCatalog.profile(selectedPersona).displayName}", color = accentColor)
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        StatusCard(
            "Gemini text",
            if (deviceClient.hasPermission("AI_TEXT")) "Server-authorized text enabled" else "Pairing permission required"
        )
        StatusCard(
            "Devices",
            if (deviceClient.hasPermission("COMMAND_SEND") || deviceClient.hasPermission("COMMAND_RECEIVE")) {
                "Paired device session"
            } else {
                "Pair from Android"
            }
        )
        StatusCard(
            "Memory",
            if (deviceClient.hasPermission("MEMORY_READ")) "Search permission granted" else "Off until you approve it"
        )
    }
    StatusPanel(
        "Windows desktop foundation",
        "$integrationStatus\nText conversations use the server-side Gemini gateway. Pairing, user-approved Android commands, and allowlisted local Windows actions are available when the backend is deployed. Gemini Live voice and full task synchronization remain unavailable."
    )
}

@Composable
private fun ConversationPanel(
    selectedPersona: PersonaId,
    deviceClient: DesktopDeviceClient,
    integrationStatus: String,
    onIntegrationStatus: (String) -> Unit
) {
    val scope = rememberCoroutineScope()
    val messages = remember { mutableStateListOf<Pair<String, String>>() }
    var input by remember { mutableStateOf("") }
    var sending by remember { mutableStateOf(false) }
    Text("Text conversation · ${PersonaCatalog.profile(selectedPersona).displayName}", color = accentColor)
    Text("Gemini Live voice is not connected on Windows. Text requests use the server-side gateway.", color = mutedColor)
    messages.takeLast(16).forEach { (speaker, text) ->
        Card(
            modifier = Modifier.fillMaxWidth(),
            backgroundColor = if (speaker == "You") panelColor else Color(0xFF202C34)
        ) {
            Column(Modifier.fillMaxWidth().padding(14.dp)) {
                Text(speaker, color = accentColor, fontSize = 12.sp)
                Spacer(Modifier.height(4.dp))
                Text(text, color = Color.White)
            }
        }
    }
    OutlinedTextField(
        value = input,
        onValueChange = { input = it.take(30_000) },
        enabled = !sending,
        modifier = Modifier.fillMaxWidth(),
        label = { Text("Message HOPE") }
    )
    Button(
        enabled = !sending && input.isNotBlank(),
        onClick = {
            val userMessage = input.trim()
            val conversationContext = messages.takeLast(10).joinToString("\n") { (speaker, text) ->
                "$speaker: $text"
            }
            input = ""
            messages += "You" to userMessage
            sending = true
            scope.launch {
                try {
                    if (!deviceClient.hasPairedCredential() && !deviceClient.hasPermission("AI_TEXT")) {
                        error("Pair this Windows device and approve the Gemini text permission on Android.")
                    }
                    val memory = if (deviceClient.hasPermission("MEMORY_READ")) {
                        deviceClient.searchMemory(userMessage).take(2_500)
                    } else {
                        ""
                    }
                    val personaInstruction = when (selectedPersona) {
                        PersonaId.HOPE -> "Be friendly, organized, and clear."
                        PersonaId.ULTRON -> "Be strategic, direct, and focused on efficient execution."
                        PersonaId.EDITH -> "Be analytical and prioritize evidence, deadlines, and dependencies."
                        PersonaId.FRIDAY -> "Be conversational, warm, and supportive."
                    }
                    val instruction = buildString {
                        append("You are ${PersonaCatalog.profile(selectedPersona).displayName}, HOPE's assistant persona. ")
                        append(personaInstruction)
                        if (memory.isNotBlank()) {
                            append("\nUse these user-authorized memory search results only as fallible context:\n")
                            append(memory)
                        }
                    }.take(4_000)
                    val prompt = if (conversationContext.isBlank()) userMessage else {
                        "$conversationContext\nYou: $userMessage"
                    }
                    val answer = deviceClient.generateText(prompt, instruction)
                    messages += PersonaCatalog.profile(selectedPersona).displayName to answer
                    onIntegrationStatus("Text gateway responded as ${selectedPersona.name}.")
                } catch (error: CancellationException) {
                    throw error
                } catch (error: Exception) {
                    val message = error.message ?: "The request failed."
                    messages += "HOPE" to "I couldn't send that request: $message"
                    onIntegrationStatus(message)
                } finally {
                    sending = false
                }
            }
        }
    ) {
        Text(if (sending) "Sending…" else "Send")
    }
    Text(integrationStatus, color = mutedColor, fontSize = 12.sp)
}

@Composable
private fun PersonaPanel(selectedPersona: PersonaId, onPersonaChange: (PersonaId) -> Unit) {
    Text("Shared persona definitions are loaded from :shared-core.", color = mutedColor)
    PersonaCatalog.profiles.forEach { profile ->
        OutlinedButton(
            onClick = { onPersonaChange(profile.id) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "${if (profile.id == selectedPersona) "✓  " else ""}${profile.displayName}  ·  ${profile.activationMessage}"
            )
        }
    }
}

@Composable
private fun MemoryPanel(
    deviceClient: DesktopDeviceClient,
    integrationStatus: String,
    onIntegrationStatus: (String) -> Unit
) {
    val scope = rememberCoroutineScope()
    var query by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    var busy by remember { mutableStateOf(false) }
    if (!deviceClient.hasPermission("MEMORY_READ")) {
        StatusPanel(
            "Cloud memory search is not authorized.",
            "Pair this Windows device and explicitly grant memory search on Android. This desktop can search only; it cannot add or delete memories."
        )
        return
    }
    Text("Search authorized cloud memories and source conversation evidence.", color = mutedColor)
    OutlinedTextField(
        value = query,
        onValueChange = { query = it.take(2_000) },
        enabled = !busy,
        modifier = Modifier.fillMaxWidth(),
        label = { Text("Search memory") }
    )
    Button(
        enabled = !busy && query.isNotBlank(),
        onClick = {
            busy = true
            scope.launch {
                try {
                    result = deviceClient.searchMemory(query.trim())
                        .ifBlank { "No matching authorized records were found." }
                    onIntegrationStatus("Cloud memory search completed.")
                } catch (error: CancellationException) {
                    throw error
                } catch (error: Exception) {
                    result = "Memory search failed: ${error.message ?: "unknown error"}"
                    onIntegrationStatus(result)
                } finally {
                    busy = false
                }
            }
        }
    ) { Text(if (busy) "Searching…" else "Search") }
    if (result.isNotBlank()) StatusPanel("Search results", result)
    Text(integrationStatus, color = mutedColor, fontSize = 12.sp)
}

@Composable
private fun DevicePanel(
    deviceClient: DesktopDeviceClient,
    nativeActionPort: WindowsNativeActionPort,
    integrationStatus: String,
    onIntegrationStatus: (String) -> Unit
) {
    val scope = rememberCoroutineScope()
    var localStatus by remember { mutableStateOf(integrationStatus) }
    var pairingCode by remember { mutableStateOf("") }
    var taskTitle by remember { mutableStateOf("") }
    var taskDraftId by remember { mutableStateOf(UUID.randomUUID().toString()) }
    var timerSeconds by remember { mutableStateOf("300") }
    var devices by remember { mutableStateOf(emptyList<DesktopPairedDevice>()) }
    var busy by remember { mutableStateOf(false) }
    var queuedCommands by remember { mutableStateOf(emptyList<DesktopIncomingCommand>()) }
    var commandForReview by remember { mutableStateOf<DesktopIncomingCommand?>(null) }

    LaunchedEffect(integrationStatus) {
        localStatus = integrationStatus
        if (deviceClient.hasPermission("COMMAND_SEND")) {
            try {
                devices = deviceClient.listDevices()
            } catch (error: CancellationException) {
                throw error
            } catch (error: Exception) {
                localStatus = error.message ?: "Paired devices could not be loaded."
            }
        }
    }

    Text(
        "Pairing is approved from HOPE on Android. Commands are allowlisted, expire after 10 minutes, and are reviewed before execution.",
        color = mutedColor
    )
    Button(
        enabled = !busy && deviceClient.isConfigured(),
        onClick = {
            busy = true
            pairingCode = ""
            scope.launch {
                try {
                    val computerName = System.getenv("COMPUTERNAME")
                        ?.takeIf(String::isNotBlank)
                        ?: "Windows desktop"
                    val challenge = deviceClient.createPairingChallenge(computerName)
                    pairingCode = challenge.code
                    localStatus = "Enter this code in HOPE → Settings → Paired devices on Android. Waiting for approval…"
                    while (kotlin.coroutines.coroutineContext.isActive &&
                        System.currentTimeMillis() < challenge.expiresAtEpochMillis
                    ) {
                        val pairing = deviceClient.pairingStatus(challenge.claimSecret)
                        if (pairing.approved) {
                            val deviceId = deviceClient.finishPairing(challenge.claimSecret)
                            pairingCode = ""
                            localStatus = "Windows device paired and session protected. Device ID: $deviceId"
                            if (deviceClient.hasPermission("COMMAND_SEND")) {
                                devices = deviceClient.listDevices()
                            }
                            onIntegrationStatus("Windows device session is active.")
                            break
                        }
                        delay(2_000)
                    }
                    if (pairingCode.isNotBlank()) {
                        localStatus = "Pairing code expired. Start a new pairing request."
                        pairingCode = ""
                    }
                } catch (error: CancellationException) {
                    throw error
                } catch (error: Exception) {
                    localStatus = error.message ?: "Pairing failed."
                    onIntegrationStatus(localStatus)
                } finally {
                    busy = false
                }
            }
        }
    ) { Text(if (busy) "Waiting for Android approval…" else "Pair this Windows device") }
    if (pairingCode.isNotBlank()) {
        Card(backgroundColor = panelColor, modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Pairing code", color = accentColor)
                Text(pairingCode, fontSize = 30.sp)
                Text("Only enter this code in HOPE on your signed-in Android phone.", color = mutedColor)
            }
        }
    }

    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Button(
            enabled = !busy && deviceClient.hasPermission("COMMAND_SEND"),
            onClick = {
                busy = true
                scope.launch {
                    try {
                        devices = deviceClient.listDevices()
                        localStatus = "Paired devices refreshed."
                    } catch (error: CancellationException) {
                        throw error
                    } catch (error: Exception) {
                        localStatus = error.message ?: "Device list could not be refreshed."
                    } finally {
                        busy = false
                    }
                }
            }
        ) { Text("Refresh devices") }
        Button(
            enabled = !busy && deviceClient.hasPermission("COMMAND_RECEIVE"),
            onClick = {
                busy = true
                scope.launch {
                    try {
                        val commands = deviceClient.pollCommands()
                        queuedCommands = commands.drop(1)
                        commandForReview = commands.firstOrNull()
                        localStatus = if (commands.isEmpty()) {
                            "No pending Windows commands."
                        } else {
                            "Review the incoming command before allowing it."
                        }
                    } catch (error: CancellationException) {
                        throw error
                    } catch (error: Exception) {
                        localStatus = error.message ?: "Pending commands could not be loaded."
                    } finally {
                        busy = false
                    }
                }
            }
        ) { Text(if (busy) "Working…" else "Check incoming Windows commands") }
    }

    if (deviceClient.hasPermission("COMMAND_SEND")) {
        val androidDevices = devices.filter {
            it.platform == "ANDROID" && !it.revoked &&
                it.permissionScopes.contains("COMMAND_RECEIVE")
        }
        Text("Android destinations", color = accentColor, fontSize = 18.sp)
        if (androidDevices.isEmpty()) {
            Text("Register your Android phone in HOPE → Settings → Paired devices first.", color = mutedColor)
        }
        androidDevices.forEach { device ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                backgroundColor = panelColor
            ) {
                Column(
                    Modifier.fillMaxWidth().padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("${device.displayName} · ${device.presence}", color = accentColor)
                    Text("ID: ${device.deviceId}", color = mutedColor, fontSize = 11.sp)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            enabled = !busy,
                            onClick = {
                                val seconds = timerSeconds.toIntOrNull()
                                if (seconds == null || seconds !in 1..86_400) {
                                    localStatus = "Timer length must be between 1 and 86,400 seconds."
                                } else {
                                    scope.launch {
                                        busy = true
                                        try {
                                            val id = deviceClient.createCommand(
                                                device.deviceId,
                                                JSONObject()
                                                    .put("type", "create_timer")
                                                    .put(
                                                        "args",
                                                        JSONObject()
                                                            .put("durationSeconds", seconds)
                                                            .put("label", "Windows timer")
                                                    )
                                            )
                                            localStatus = "Timer command $id is queued. Android must be online and you must approve it there."
                                        } catch (error: Exception) {
                                            if (error is CancellationException) throw error
                                            localStatus = error.message ?: "Timer command could not be sent."
                                        } finally {
                                            busy = false
                                        }
                                    }
                                }
                            }
                        ) { Text("Send timer") }
                        Button(
                            enabled = !busy && taskTitle.isNotBlank(),
                            onClick = {
                                scope.launch {
                                    busy = true
                                    try {
                                        val id = deviceClient.createCommand(
                                            device.deviceId,
                                            JSONObject()
                                                .put("type", "upsert_task")
                                                .put(
                                                    "args",
                                                    JSONObject()
                                                        .put("taskId", taskDraftId)
                                                        .put("title", taskTitle.trim())
                                                        .put("description", "")
                                                        .put("priority", "MEDIUM")
                                                        .put("deadlineAtEpochMillis", JSONObject.NULL)
                                                )
                                        )
                                        localStatus = "Task command $id is queued. Android must approve it before saving."
                                        taskTitle = ""
                                        taskDraftId = UUID.randomUUID().toString()
                                    } catch (error: Exception) {
                                        if (error is CancellationException) throw error
                                        localStatus = error.message ?: "Task command could not be sent."
                                    } finally {
                                        busy = false
                                    }
                                }
                            }
                        ) { Text("Send task") }
                    }
                    OutlinedTextField(
                        value = timerSeconds,
                        onValueChange = { timerSeconds = it.filter(Char::isDigit).take(5) },
                        enabled = !busy,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Timer seconds") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )
                    OutlinedTextField(
                        value = taskTitle,
                        onValueChange = {
                            val updatedTitle = it.take(200)
                            if (updatedTitle != taskTitle) taskDraftId = UUID.randomUUID().toString()
                            taskTitle = updatedTitle
                        },
                        enabled = !busy,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Task title to send to Android") }
                    )
                }
            }
        }
    }
    devices.forEach { device ->
        if (device.platform == "WINDOWS") {
            Text(
                "${device.displayName} · ${device.presence} · ${device.permissionScopes.joinToString()}",
                color = mutedColor,
                fontSize = 12.sp
            )
        }
    }
    StatusPanel("Device status", localStatus)
    if (nativeActionPort.lastLocalOutput.isNotBlank()) {
        StatusPanel("Last local action", nativeActionPort.lastLocalOutput)
    }

    commandForReview?.let { command ->
        AlertDialog(
            onDismissRequest = { },
            title = { Text("Review Windows action") },
            text = {
                Text(
                    "${describeDesktopCommand(command)}\n\nThis action came from a paired device. Confirm only if you recognize it."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        commandForReview = null
                        busy = true
                        scope.launch {
                            try {
                                if (!deviceClient.beginCommandExecution(command.commandId)) {
                                    deviceClient.completeCommand(
                                        commandId = command.commandId,
                                        status = CommandStatus.FAILED.name,
                                        verified = false,
                                        detailCode = "duplicate_execution_suppressed",
                                        message = "This command was already claimed locally and was not executed again."
                                    )
                                    localStatus = "Duplicate command delivery suppressed; prior outcome may be unknown."
                                } else {
                                    val output = executeWindowsCommand(
                                        deviceClient,
                                        nativeActionPort,
                                        command
                                    )
                                    localStatus = output
                                    onIntegrationStatus("Windows command completed.")
                                }
                            } catch (error: CancellationException) {
                                throw error
                            } catch (error: Exception) {
                                localStatus = "Windows action failed: ${error.message ?: "unknown error"}"
                                onIntegrationStatus(localStatus)
                                try {
                                    deviceClient.completeCommand(
                                        commandId = command.commandId,
                                        status = CommandStatus.FAILED.name,
                                        verified = false,
                                        detailCode = "windows_execution_outcome_unknown",
                                        message = localStatus
                                    )
                                    deviceClient.recordCommandExecution(
                                        command.commandId,
                                        CommandStatus.FAILED.name
                                    )
                                } catch (reportError: Exception) {
                                    localStatus += "\nThe backend could not record the result: ${reportError.message ?: "unknown error"}"
                                }
                            } finally {
                                busy = false
                                commandForReview = queuedCommands.firstOrNull()
                                queuedCommands = queuedCommands.drop(1)
                            }
                        }
                    }
                ) { Text("Execute") }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        commandForReview = null
                        scope.launch {
                            try {
                                deviceClient.completeCommand(
                                    commandId = command.commandId,
                                    status = CommandStatus.CANCELLED.name,
                                    verified = false,
                                    detailCode = "user_declined",
                                    message = "User declined the action."
                                )
                                deviceClient.recordCommandExecution(
                                    command.commandId,
                                    CommandStatus.CANCELLED.name
                                )
                                localStatus = "Command declined and recorded."
                            } catch (error: Exception) {
                                if (error is CancellationException) throw error
                                localStatus = error.message ?: "Declined command result could not be recorded."
                            } finally {
                                commandForReview = queuedCommands.firstOrNull()
                                queuedCommands = queuedCommands.drop(1)
                            }
                        }
                    }
                ) { Text("Deny") }
            }
        )
    }
}

@Composable
private fun StatusPanel(title: String, description: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        backgroundColor = panelColor,
        elevation = 2.dp
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(title, color = accentColor, fontSize = 18.sp)
            Text(description, color = mutedColor)
        }
    }
}

private suspend fun executeWindowsCommand(
    deviceClient: DesktopDeviceClient,
    actionPort: WindowsNativeActionPort,
    incoming: DesktopIncomingCommand
): String {
    val userId = deviceClient.userId()
        ?: error("The authenticated device session has no user identity.")
    val localDeviceId = deviceClient.localDeviceId()
        ?: error("The authenticated device session has no local device identity.")
    val action = parseWindowsAction(incoming)
    if (action == null) {
        deviceClient.completeCommand(
            commandId = incoming.commandId,
            status = CommandStatus.REJECTED.name,
            verified = false,
            detailCode = "action_not_allowlisted",
            message = "This action is not supported by the Windows client."
        )
        deviceClient.recordCommandExecution(
            incoming.commandId,
            CommandStatus.REJECTED.name
        )
        return "Unsupported command rejected."
    }

    val command = DeviceCommand(
        commandId = incoming.commandId,
        idempotencyKey = incoming.idempotencyKey,
        userId = userId,
        sourceDeviceId = incoming.sourceDeviceId,
        destinationDeviceId = localDeviceId,
        createdAtEpochMillis = incoming.createdAtEpochMillis,
        expiresAtEpochMillis = incoming.expiresAtEpochMillis,
        requiredPermissions = setOf(DeviceCommandPolicy.requiredPermission(action)),
        riskCategory = DeviceCommandPolicy.riskCategory(action),
        action = action
    )
    val adapter = WindowsActionAdapter(
        authenticatedUserId = userId,
        localDeviceId = localDeviceId,
        grantedPermissions = { setOf(DeviceCommandPolicy.requiredPermission(action)) },
        confirmation = WindowsConfirmation { true },
        actionPort = actionPort
    )
    val result = adapter.execute(command, System.currentTimeMillis())
    val message = actionPort.lastLocalOutput.ifBlank { result.detailCode }
    deviceClient.completeCommand(
        commandId = incoming.commandId,
        status = result.status.name,
        verified = result.verified,
        detailCode = result.detailCode,
        message = message
    )
    deviceClient.recordCommandExecution(incoming.commandId, result.status.name)
    return "${result.status}: $message"
}

internal fun parseWindowsAction(incoming: DesktopIncomingCommand): DeviceAction? =
    when (incoming.type) {
        "open_permitted_app" -> DeviceAction.OpenPermittedApp(
            incoming.args.optString("appId")
        )
        "find_permitted_files" -> DeviceAction.FindPermittedFiles(
            rootId = incoming.args.optString("rootId"),
            query = incoming.args.optString("query")
        )
        "lock_desktop" -> DeviceAction.LockDesktop
        "display_desktop_task_status" -> DeviceAction.DisplayDesktopTaskStatus
        else -> null
    }

private fun describeDesktopCommand(command: DesktopIncomingCommand): String =
    when (command.type) {
        "open_permitted_app" ->
            "Open the allowlisted app '${command.args.optString("appId")}'?"
        "find_permitted_files" ->
            "Search '${command.args.optString("query")}' under the permitted ${command.args.optString("rootId")} folder?"
        "lock_desktop" -> "Lock this Windows workstation now?"
        "display_desktop_task_status" ->
            "Read the Windows task status? (Task synchronization is currently unavailable.)"
        else -> "Unsupported action '${command.type}'."
    }

@Composable
private fun StatusCard(title: String, detail: String) {
    Card(
        modifier = Modifier.width(250.dp),
        backgroundColor = panelColor,
        elevation = 2.dp
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(title, color = accentColor, fontSize = 17.sp)
            Text(detail, color = mutedColor, fontSize = 13.sp)
        }
    }
}

private fun hopeOrbVector(): ImageVector =
    ImageVector.Builder(
        name = "HopeOrb",
        defaultWidth = 48.dp,
        defaultHeight = 48.dp,
        viewportWidth = 48f,
        viewportHeight = 48f
    ).apply {
        path(fill = SolidColor(accentColor)) {
            moveTo(24f, 3f)
            curveTo(36f, 3f, 45f, 12f, 45f, 24f)
            curveTo(45f, 36f, 36f, 45f, 24f, 45f)
            curveTo(12f, 45f, 3f, 36f, 3f, 24f)
            curveTo(3f, 12f, 12f, 3f, 24f, 3f)
            close()
        }
        path(fill = SolidColor(Color(0xFF10131A))) {
            moveTo(20f, 14f)
            lineTo(20f, 34f)
            lineTo(24f, 34f)
            lineTo(24f, 26f)
            lineTo(32f, 26f)
            lineTo(32f, 34f)
            lineTo(36f, 34f)
            lineTo(36f, 14f)
            lineTo(32f, 14f)
            lineTo(32f, 22f)
            lineTo(24f, 22f)
            lineTo(24f, 14f)
            close()
        }
    }.build()
