package com.jarvis.assistant.finance.domain

enum class Risk { LOW, MEDIUM, HIGH }

enum class Origin { USER, UNTRUSTED_CONTENT }

/** Agent jo kaam kar sakta hai, har ek ka risk fixed hai. */
enum class AgentAction(val risk: Risk) {
    READ_FINANCE(Risk.LOW),
    READ_MAIL(Risk.LOW),
    SEARCH_WEB(Risk.LOW),
    SPEAK(Risk.LOW),
    DRAFT_MAIL(Risk.MEDIUM),
    PREPARE_PAYMENT(Risk.MEDIUM),
    SEND_MAIL(Risk.HIGH),
    SEND_WHATSAPP(Risk.HIGH),
    DELETE_DATA(Risk.HIGH),
    /** Agent isse kabhi nahi chala sakta. Payment sirf UI ke Confirm button se hota hai. */
    PAY(Risk.HIGH)
}

sealed class GateResult {
    object Allow : GateResult()
    object NeedsUserConfirm : GateResult()
    data class Deny(val reason: String) : GateResult()
}

/**
 * Ek agent run ka guard: step limit + prompt-injection se bachav.
 * Agar run mein mail/SMS/WhatsApp ka content padha gaya (readUntrusted),
 * to uske baad ke saare actions "untrusted" maane jaate hain.
 */
class AgentRunGuard(private val maxSteps: Int = 15) {
    var steps = 0
        private set
    private var tainted = false

    fun readUntrusted() { tainted = true }

    fun check(action: AgentAction, origin: Origin = Origin.USER, userConfirmed: Boolean = false): GateResult {
        steps++
        if (steps > maxSteps) return GateResult.Deny("Step limit ($maxSteps) poori ho gayi, agent ruk gaya.")
        if (action == AgentAction.PAY) {
            return GateResult.Deny("Payment agent nahi karta. Draft banega, Confirm button tu dabayega.")
        }
        val untrusted = tainted || origin == Origin.UNTRUSTED_CONTENT
        return when (action.risk) {
            Risk.LOW -> GateResult.Allow
            Risk.MEDIUM -> if (untrusted && !userConfirmed) GateResult.NeedsUserConfirm else GateResult.Allow
            Risk.HIGH -> when {
                untrusted && !userConfirmed -> GateResult.Deny("Mail/message ke content se aaya risky kaam block kiya.")
                !userConfirmed -> GateResult.NeedsUserConfirm
                else -> GateResult.Allow
            }
        }
    }
}
