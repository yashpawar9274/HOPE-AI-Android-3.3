package com.jarvis.assistant.ui.communication

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.documentfile.provider.DocumentFile
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.jarvis.assistant.JarvisApp
import com.jarvis.assistant.autoreply.ChatBackupImporter
import com.jarvis.assistant.autoreply.CommunicationProfileProposal
import com.jarvis.assistant.autoreply.CommunicationStyleAnalyzer
import com.jarvis.assistant.autoreply.NotificationIntelligenceStore
import com.jarvis.assistant.ui.files.FileAnalysisActivity
import com.jarvis.assistant.ui.settings.AutoReplySettingsActivity
import com.jarvis.assistant.ui.settings.ContactReplyProfilesActivity
import com.jarvis.assistant.ui.settings.NotificationAppsActivity
import com.jarvis.assistant.ui.settings.NotificationInboxActivity
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import java.io.IOException
import java.util.Locale

class CommunicationIntelligenceActivity : ComponentActivity() {
    private val app by lazy { application as JarvisApp }

    override fun onCreate(savedInstanceState: Bundle?) {
        com.jarvis.assistant.util.ThemeManager.applyTheme(this)
        super.onCreate(savedInstanceState)
        setContent { CommunicationIntelligenceScreen(this, app) }
    }
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
private fun CommunicationIntelligenceScreen(
    activity: CommunicationIntelligenceActivity,
    app: JarvisApp
) {
    val navController = rememberNavController()
    val backStack by navController.currentBackStackEntryAsState()
    val selectedRoute = backStack?.destination?.route ?: PERSONAL_ROUTE

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Color(0xFF63D8FF),
        secondary = Color(0xFF7AAEFF),
        background = Color(0xFF071521),
        surface = Color(0xFF102331),
        onPrimary = Color(0xFF00202B),
        onBackground = Color(0xFFEAF6FF),
        onSurface = Color(0xFFEAF6FF)
    )) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Communication Intelligence") },
                    navigationIcon = {
                        OutlinedButton(onClick = activity::finish) { Text("Back") }
                    }
                )
            }
        ) { insets ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(insets)
            ) {
                TabRow(selectedTabIndex = if (selectedRoute == BUSINESS_ROUTE) 1 else 0) {
                    Tab(
                        selected = selectedRoute == PERSONAL_ROUTE,
                        onClick = { navController.navigateTo(PERSONAL_ROUTE) },
                        text = { Text("PERSONAL") }
                    )
                    Tab(
                        selected = selectedRoute == BUSINESS_ROUTE,
                        onClick = { navController.navigateTo(BUSINESS_ROUTE) },
                        text = { Text("BUSINESS") }
                    )
                }
                NavHost(
                    navController = navController,
                    startDestination = PERSONAL_ROUTE,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(PERSONAL_ROUTE) {
                        PersonalCommunicationScreen(activity, app)
                    }
                    composable(BUSINESS_ROUTE) {
                        BusinessCommunicationScreen(activity)
                    }
                }
            }
        }
    }
}

@Composable
private fun PersonalCommunicationScreen(
    activity: CommunicationIntelligenceActivity,
    app: JarvisApp
) {
    val scope = rememberCoroutineScope()
    val savedProfiles by app.communicationProfileRepository.profiles.collectAsState(initial = emptyList())
    var ownerName by rememberSaveable { mutableStateOf("Me") }
    var importStatus by rememberSaveable {
        mutableStateOf("Chat backups are analyzed locally. Only confirmed style summaries are saved.")
    }
    var loading by rememberSaveable { mutableStateOf(false) }
    var proposal by remember { mutableStateOf<CommunicationProfileProposal?>(null) }
    var confirmDelete by rememberSaveable { mutableStateOf(false) }
    var paused by rememberSaveable {
        mutableStateOf(NotificationIntelligenceStore.isPaused(activity))
    }
    var mediaConsent by rememberSaveable {
        mutableStateOf(NotificationIntelligenceStore.isMediaProcessingEnabled(activity))
    }

    val backupPicker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri == null) {
            importStatus = "Import cancelled."
        } else {
            val name = DocumentFile.fromSingleUri(activity, uri)?.name ?: "selected backup"
            importStatus = "Reading $name locally…"
            loading = true
            scope.launch {
                try {
                    val backup = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                        val input = activity.contentResolver.openInputStream(uri)
                            ?: throw IOException("Android could not open the selected chat backup.")
                        ChatBackupImporter.parse(
                            input,
                            ownerName.trim().takeIf(String::isNotBlank)?.let { setOf(it) }.orEmpty()
                        )
                    }
                    proposal = CommunicationStyleAnalyzer.proposeProfiles(backup, setOf(ownerName.trim()))
                    importStatus =
                        "Found ${backup.messages.size} messages across ${backup.participants.size} participants. Review before saving."
                } catch (cancelled: CancellationException) {
                    throw cancelled
                } catch (error: Exception) {
                    Log.e(TAG, "WhatsApp backup import failed.", error)
                    importStatus = error.message ?: "Could not read the selected chat backup."
                } finally {
                    loading = false
                }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        FeatureCard(
            title = "Personal communication",
            description = "Draft-first by default. HOPE does not send a personal reply unless an enabled, supported approval rule allows it."
        ) {
            OutlinedTextField(
                value = ownerName,
                onValueChange = { ownerName = it.take(80) },
                label = { Text("Your name in the exported chat") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                enabled = !loading,
                onClick = { backupPicker.launch(arrayOf("text/plain")) },
                modifier = Modifier.fillMaxWidth()
            ) { Text(if (loading) "Reading backup…" else "Import WhatsApp TXT backup") }
            Text(importStatus, style = MaterialTheme.typography.bodySmall)

            proposal?.let { candidate ->
                Text(
                    "Proposed ${candidate.contactProfiles.size} contact profile(s). Relationship categories are left unset.",
                    style = MaterialTheme.typography.bodyMedium
                )
                Button(
                    enabled = !loading,
                    onClick = {
                        scope.launch {
                            try {
                                app.communicationProfileRepository.saveConfirmed(candidate)
                                proposal = null
                                importStatus = "Confirmed style summaries saved. The imported backup itself was not retained."
                            } catch (cancelled: CancellationException) {
                                throw cancelled
                            } catch (error: Exception) {
                                Log.e(TAG, "Could not save confirmed communication profiles.", error)
                                importStatus = error.message ?: "Could not save communication profiles."
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Confirm and save derived profiles") }
                OutlinedButton(
                    onClick = {
                        proposal = null
                        importStatus = "Proposed profiles discarded; the backup was not saved."
                    },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Discard proposal") }
            }

            if (savedProfiles.isNotEmpty()) {
                Text("${savedProfiles.size} confirmed local profile(s)")
                savedProfiles.take(8).forEach { profile ->
                    Text(
                        "${profile.displayName} · ${profile.profileType} · ${profile.detectedLanguage} · " +
                            String.format(Locale.ROOT, "%.1f", profile.averageWordsPerMessage) + " words/message",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                OutlinedButton(
                    onClick = { confirmDelete = true },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Delete saved communication profiles") }
            }
        }

        FeatureCard(
            title = "Image and voice-note intelligence",
            description = "Choose an image or supported audio file. HOPE shows what will be sent and asks before uploading it to Gemini."
        ) {
            Button(
                onClick = {
                    activity.startActivity(
                        Intent(activity, FileAnalysisActivity::class.java)
                            .putExtra(FileAnalysisActivity.EXTRA_START_PICKER, true)
                    )
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Analyze image or voice note") }
        }

        FeatureCard(
            title = "Notification processing controls",
            description = "Android notification access is permission-gated. Notification media analysis is off until you enable it."
        ) {
            OutlinedButton(
                onClick = {
                    activity.startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Notification access settings") }
            OutlinedButton(
                onClick = {
                    activity.startActivity(Intent(activity, NotificationAppsActivity::class.java))
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Choose monitored apps") }
            OutlinedButton(
                onClick = {
                    activity.startActivity(Intent(activity, NotificationInboxActivity::class.java))
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Personal activity history") }
            OutlinedButton(
                onClick = {
                    activity.startActivity(Intent(activity, ContactReplyProfilesActivity::class.java))
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Contact reply profiles") }
            OutlinedButton(
                onClick = {
                    activity.startActivity(Intent(activity, AutoReplySettingsActivity::class.java))
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Reply approval settings") }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Emergency pause all notification automation", modifier = Modifier.weight(1f))
                Switch(
                    checked = paused,
                    onCheckedChange = { enabled ->
                        try {
                            NotificationIntelligenceStore.setPaused(activity, enabled)
                            paused = enabled
                        } catch (error: Exception) {
                            Log.e(TAG, "Could not update emergency pause state.", error)
                        }
                    }
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    "Allow monitored image/audio attachments to be sent to Gemini",
                    modifier = Modifier.weight(1f)
                )
                Switch(
                    checked = mediaConsent,
                    onCheckedChange = { enabled ->
                        try {
                            NotificationIntelligenceStore.setMediaProcessingEnabled(activity, enabled)
                            mediaConsent = enabled
                        } catch (error: Exception) {
                            Log.e(TAG, "Could not save media-processing consent.", error)
                        }
                    }
                )
            }
        }
    }

    if (confirmDelete) {
        AlertDialog(
            onDismissRequest = { confirmDelete = false },
            title = { Text("Delete confirmed profiles?") },
            text = { Text("This removes HOPE's locally saved derived communication summaries. The source backup was not retained.") },
            confirmButton = {
                Button(onClick = {
                    confirmDelete = false
                    scope.launch {
                        try {
                            app.communicationProfileRepository.deleteAll()
                            importStatus = "Saved communication profiles deleted."
                        } catch (error: Exception) {
                            Log.e(TAG, "Could not delete communication profiles.", error)
                            importStatus = error.message ?: "Could not delete saved profiles."
                        }
                    }
                }) { Text("Delete") }
            },
            dismissButton = {
                OutlinedButton(onClick = { confirmDelete = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun BusinessCommunicationScreen(activity: CommunicationIntelligenceActivity) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        FeatureCard(
            title = "Official WhatsApp Business Platform",
            description = "Business mode is separate from personal WhatsApp. The backend webhook and approval-gated sender are source-only until deployed; tokens belong in backend secrets, never in this APK."
        ) {
            Text(
                "The source includes signed Meta webhook intake and a server route that sends only an explicitly approved, linked business draft. This screen does not yet configure business profiles, show an inbox or approval queue, retrieve business knowledge, or send automatic replies.",
                style = MaterialTheme.typography.bodyMedium
            )
            OutlinedButton(
                onClick = {
                    activity.startActivity(
                        Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse("https://developers.facebook.com/documentation/business-messaging/whatsapp/")
                        )
                    )
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Open Meta setup documentation") }
        }
        FeatureCard(
            title = "Deployment and safety",
            description = "Apply the Supabase communication migration, deploy the webhook, and configure Meta secrets before connecting a business account. Inbound messages are deduplicated; outbound sends require a linked draft marked approved."
        ) {
            Text("No live Meta connection, business profile setup, knowledge retrieval, or automatic reply is available from this screen.")
        }
    }
}

@Composable
private fun FeatureCard(
    title: String,
    description: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            content = {
                Text(title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                Text(description, style = MaterialTheme.typography.bodySmall)
                content()
            }
        )
    }
}

private fun NavHostController.navigateTo(route: String) {
    navigate(route) {
        popUpTo(graph.startDestinationId) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}

private const val PERSONAL_ROUTE = "personal"
private const val BUSINESS_ROUTE = "business"
private const val TAG = "CommunicationIntelligence"
