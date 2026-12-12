package com.jarvis.assistant.finance.ui

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jarvis.assistant.finance.data.AccountEntity
import com.jarvis.assistant.finance.data.PayeeEntity
import com.jarvis.assistant.finance.domain.Money
import com.jarvis.assistant.finance.pay.BiometricGate
import com.jarvis.assistant.finance.pay.PaymentLauncher
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}

private val money = KeyboardOptions(keyboardType = KeyboardType.Decimal)

/** Ye hai poori Finance screen. Apne nav mein ya FinanceActivity.start(context) se kholo. */
@Composable
fun HopeFinanceScreen(vm: FinanceViewModel = viewModel()) {
    var tab by remember { mutableIntStateOf(0) }
    val msg by vm.message.collectAsState()
    Column(Modifier.fillMaxSize().systemBarsPadding()) {
        PermissionCard()
        TabRow(selectedTabIndex = tab) {
            listOf("Overview", "Entries", "Pay", "Settings").forEachIndexed { i, t ->
                Tab(selected = tab == i, onClick = { tab = i }, text = { Text(t) })
            }
        }
        msg?.let {
            Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(it, color = MaterialTheme.colorScheme.primary)
                TextButton(onClick = { vm.message.value = null }) { Text("OK") }
            }
        }
        when (tab) {
            0 -> OverviewTab(vm)
            1 -> EntriesTab(vm)
            2 -> PayTab(vm)
            else -> SettingsTab(vm)
        }
    }
}

@Composable
private fun PermissionCard() {
    val ctx = LocalContext.current
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {}
    Card(Modifier.fillMaxWidth().padding(8.dp)) {
        Column(Modifier.padding(12.dp)) {
            Text("Permissions (ek baar do)", fontWeight = FontWeight.Bold)
            Text(
                "Incoming bank SMS permission se transactions padhe jaate hain. UPI notifications sirf tab process honge jab Settings tab mein tracking on karoge.",
                style = MaterialTheme.typography.bodySmall
            )
            Row(Modifier.padding(top = 6.dp)) {
                Button(onClick = {
                    val perms = if (Build.VERSION.SDK_INT >= 33)
                        arrayOf(Manifest.permission.RECEIVE_SMS, Manifest.permission.POST_NOTIFICATIONS)
                    else arrayOf(Manifest.permission.RECEIVE_SMS)
                    launcher.launch(perms)
                }) { Text("SMS + Alerts") }
                Spacer(Modifier.width(8.dp))
                OutlinedButton(onClick = {
                    ctx.startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
                }) { Text("UPI notif access") }
            }
        }
    }
}

@Composable
private fun TextDialog(
    title: String, fields: List<String>, onDismiss: () -> Unit, onOk: (List<String>) -> Unit,
    numeric: Set<Int> = emptySet()
) {
    val values = remember { mutableStateOf(List(fields.size) { "" }) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            Column {
                fields.forEachIndexed { i, label ->
                    OutlinedTextField(
                        value = values.value[i],
                        onValueChange = { v -> values.value = values.value.toMutableList().also { it[i] = v } },
                        label = { Text(label) }, singleLine = true,
                        keyboardOptions = if (i in numeric) money else KeyboardOptions.Default
                    )
                }
            }
        },
        confirmButton = { TextButton(onClick = { onOk(values.value); onDismiss() }) { Text("Save") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

// ---------------- Overview ----------------

@Composable
private fun OverviewTab(vm: FinanceViewModel) {
    val accounts by vm.accounts.collectAsState()
    val report by vm.report.collectAsState()
    val answer by vm.answer.collectAsState()
    var addAcc by remember { mutableStateOf(false) }
    var editAcc by remember { mutableStateOf<AccountEntity?>(null) }
    var question by remember { mutableStateOf("") }
    val periodKey by vm.periodKey.collectAsState()

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Balance", style = MaterialTheme.typography.titleMedium)
        if (accounts.isEmpty()) Text("Koi account nahi. Neeche add karo, ya pehla bank SMS aate hi account khud ban jayega.")
        accounts.forEach { a ->
            Card(Modifier.fillMaxWidth()) {
                Row(Modifier.padding(12.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column {
                        Text(a.name, fontWeight = FontWeight.Bold)
                        Text(
                            if (a.balanceKnown) "₹" + Money.rupees(a.balancePaise) else "Balance set nahi hai",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text("source: ${a.balanceSource}", style = MaterialTheme.typography.bodySmall)
                    }
                    OutlinedButton(onClick = { editAcc = a }) { Text("Balance badlo") }
                }
            }
        }
        Button(onClick = { addAcc = true }) { Text("+ Account") }

        Text("HOPE se pucho", style = MaterialTheme.typography.titleMedium)
        OutlinedTextField(
            value = question, onValueChange = { question = it }, modifier = Modifier.fillMaxWidth(),
            label = { Text("jaise: aaj kitna kharch hua?") }
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { vm.ask(question, speak = false) }) { Text("Pucho") }
            OutlinedButton(onClick = { vm.ask(question, speak = true) }) { Text("Pucho + bolo") }
        }
        if (answer.isNotEmpty()) Text(answer)

        Text("Report", style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            listOf("today" to "Aaj", "week" to "Hafta", "month" to "Mahina", "last_month" to "Pichla").forEach { (k, l) ->
                if (periodKey == k) Button(onClick = { vm.periodKey.value = k }) { Text(l) }
                else OutlinedButton(onClick = { vm.periodKey.value = k }) { Text(l) }
            }
        }
        report?.let { r ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Kharch: ₹" + Money.rupees(r.expensePaise), fontWeight = FontWeight.Bold)
                    Text("Aaya: ₹" + Money.rupees(r.incomePaise))
                    Text("Bacha: ₹" + Money.rupees(r.netPaise))
                    Text("Transactions: ${r.count}")
                    if (r.byCategory.isNotEmpty()) {
                        Text("Category:", fontWeight = FontWeight.Bold)
                        r.byCategory.forEach { Text("• ${it.first}: ₹" + Money.rupees(it.second)) }
                    }
                    if (r.topMerchants.isNotEmpty()) {
                        Text("Top receivers:", fontWeight = FontWeight.Bold)
                        r.topMerchants.forEach { Text("• ${it.first}: ₹" + Money.rupees(it.second)) }
                    }
                }
            }
        }
    }

    if (addAcc) TextDialog(
        "Naya account", listOf("Naam (jaise HDFC)", "Last 4 digit (optional)", "Abhi ka balance ₹"),
        onDismiss = { addAcc = false }, onOk = { vm.addAccount(it[0], it[1], it[2]) }, numeric = setOf(2)
    )
    editAcc?.let { a ->
        TextDialog(
            "${a.name} ka balance", listOf("Sahi balance ₹"),
            onDismiss = { editAcc = null }, onOk = { vm.setBalance(a.id, it[0]) }, numeric = setOf(0)
        )
    }
}

// ---------------- Entries ----------------

@Composable
private fun EntriesTab(vm: FinanceViewModel) {
    val list by vm.txns.collectAsState()
    val accounts by vm.accounts.collectAsState()
    var add by remember { mutableStateOf(false) }
    var credit by remember { mutableStateOf(false) }
    val fmt = remember { SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()) }

    Column(Modifier.fillMaxSize().padding(12.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { credit = false; add = true }) { Text("− Kharch") }
            OutlinedButton(onClick = { credit = true; add = true }) { Text("+ Aaya") }
        }
        LazyColumn(Modifier.fillMaxSize().padding(top = 8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            items(list.take(300), key = { it.id }) { t ->
                Card(Modifier.fillMaxWidth()) {
                    Row(Modifier.padding(10.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text(t.counterparty ?: t.note ?: "(unknown)", fontWeight = FontWeight.Bold)
                            Text("${t.category} • ${t.source} • ${fmt.format(Date(t.timestamp))}", style = MaterialTheme.typography.bodySmall)
                        }
                        Text(
                            (if (t.isCredit) "+₹" else "−₹") + Money.rupees(t.amountPaise),
                            color = if (t.isCredit) Color(0xFF2E7D32) else Color(0xFFC62828),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
    if (add) TextDialog(
        if (credit) "Paise aaye" else "Kharch", listOf("Amount ₹", "Kisko / kisse / kyun"),
        onDismiss = { add = false },
        onOk = { vm.addManual(accounts.firstOrNull()?.id, it[0], credit, it[1]) },
        numeric = setOf(0)
    )
}

// ---------------- Pay ----------------

@Composable
private fun PayTab(vm: FinanceViewModel) {
    val ctx = LocalContext.current
    val payees by vm.payees.collectAsState()
    val draft by vm.draft.collectAsState()
    var addPayee by remember { mutableStateOf(false) }
    var payTo by remember { mutableStateOf<PayeeEntity?>(null) }
    val s = vm.settings

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            "Limit: ek payment ₹${Money.rupees(s.perPaymentPaise)}, din ka ₹${Money.rupees(s.dailyPaise)}. " +
                "Sirf saved payee ko. UPI PIN tu khud UPI app mein daalega.",
            style = MaterialTheme.typography.bodySmall
        )
        draft?.let { d ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Payment taiyar", fontWeight = FontWeight.Bold)
                    Text("${d.payee.name} (${d.payee.upiId})")
                    Text("₹" + Money.rupees(d.amountPaise) + if (d.note.isNotBlank()) " — ${d.note}" else "",
                        style = MaterialTheme.typography.titleMedium)
                    if (d.origin != "USER") Text(
                        "⚠ Ye request ${d.origin} se aayi hai, tune khud nahi banayi. Pakka ho tabhi Confirm karo.",
                        color = Color(0xFFC62828)
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(onClick = {
                            val act = ctx.findActivity()
                            fun go() = vm.confirm(d) {
                                if (act == null || !PaymentLauncher.launch(act, d.payee, d.amountPaise, d.note))
                                    vm.say("UPI app nahi mili.")
                            }
                            if (d.decision.needsBiometric) {
                                val fa = act as? FragmentActivity
                                if (fa == null) vm.say("Bade payment ke liye Activity FragmentActivity honi chahiye.")
                                else BiometricGate.authenticate(fa, "₹${Money.rupees(d.amountPaise)} bhejna hai?", { go() }) { vm.say(it) }
                            } else go()
                        }) { Text("Confirm") }
                        OutlinedButton(onClick = { vm.cancelDraft() }) { Text("Cancel") }
                    }
                }
            }
        }
        Text("Saved payees", style = MaterialTheme.typography.titleMedium)
        if (payees.isEmpty()) Text("Koi payee nahi. Pehle add karo.")
        payees.forEach { p ->
            Card(Modifier.fillMaxWidth()) {
                Row(Modifier.padding(10.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column { Text(p.name, fontWeight = FontWeight.Bold); Text(p.upiId, style = MaterialTheme.typography.bodySmall) }
                    Row {
                        Button(onClick = { payTo = p }) { Text("Pay") }
                        TextButton(onClick = { vm.deletePayee(p) }) { Text("Hatao") }
                    }
                }
            }
        }
        Button(onClick = { addPayee = true }) { Text("+ Payee") }
    }

    if (addPayee) TextDialog("Naya payee", listOf("Naam", "UPI ID (name@bank)"), { addPayee = false }, { vm.addPayee(it[0], it[1]) })
    payTo?.let { p ->
        TextDialog("${p.name} ko bhejo", listOf("Amount ₹", "Note"), { payTo = null }, { vm.createDraft(p.id, it[0], it[1]) }, numeric = setOf(0))
    }
}

// ---------------- Settings ----------------

@Composable
private fun SettingsTab(vm: FinanceViewModel) {
    val s = vm.settings
    var announce by remember { mutableStateOf(s.announceEnabled) }
    var quiet by remember { mutableStateOf(s.quietEnabled) }
    var bankOnly by remember { mutableStateOf(s.bankSenderOnly) }
    var upiTracking by remember { mutableStateOf(s.upiNotificationsEnabled) }
    var per by remember { mutableStateOf(Money.rupees(s.perPaymentPaise)) }
    var daily by remember { mutableStateOf(Money.rupees(s.dailyPaise)) }
    var bio by remember { mutableStateOf(Money.rupees(s.biometricAbovePaise)) }
    var big by remember { mutableStateOf(Money.rupees(s.bigDebitPaise)) }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SwitchRow("Payment ki awaaz mein announcement", announce) { announce = it }
        SwitchRow("Raat 11 se subah 7 chup (sirf notification)", quiet) { quiet = it }
        SwitchRow("Sirf bank-style sender ke SMS maano", bankOnly) { bankOnly = it }
        SwitchRow("UPI app notifications se payments track karo", upiTracking) {
            upiTracking = it
            s.upiNotificationsEnabled = it
        }
        Text(
            "Off by default. Isse on karne par supported UPI apps ki payment notifications local finance history mein parse hongi.",
            style = MaterialTheme.typography.bodySmall
        )
        OutlinedTextField(per, { per = it }, label = { Text("Ek payment ki limit ₹") }, singleLine = true, keyboardOptions = money)
        OutlinedTextField(daily, { daily = it }, label = { Text("Din ki limit ₹") }, singleLine = true, keyboardOptions = money)
        OutlinedTextField(bio, { bio = it }, label = { Text("Isse upar fingerprint ₹") }, singleLine = true, keyboardOptions = money)
        OutlinedTextField(big, { big = it }, label = { Text("Bade debit ka alert ₹") }, singleLine = true, keyboardOptions = money)
        Button(onClick = {
            val perPaise = Money.parseToPaise(per)
            val dailyPaise = Money.parseToPaise(daily)
            val bioPaise = Money.parseToPaise(bio)
            val bigPaise = Money.parseToPaise(big)
            if (
                perPaise == null || dailyPaise == null || bioPaise == null || bigPaise == null ||
                perPaise < 0 || dailyPaise < 0 || bioPaise < 0 || bigPaise < 0
            ) {
                vm.say("Payment limits aur alert amount sahi, non-negative rupees mein likho.")
                return@Button
            }
            s.announceEnabled = announce; s.quietEnabled = quiet; s.bankSenderOnly = bankOnly
            s.perPaymentPaise = perPaise
            s.dailyPaise = dailyPaise
            s.biometricAbovePaise = bioPaise
            s.bigDebitPaise = bigPaise
            vm.say("Settings save ho gayi.")
        }) { Text("Save") }
    }
}

@Composable
private fun SwitchRow(label: String, value: Boolean, onChange: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, Modifier.weight(1f))
        Switch(checked = value, onCheckedChange = onChange)
    }
}
