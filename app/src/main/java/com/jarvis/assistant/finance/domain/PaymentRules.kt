package com.jarvis.assistant.finance.domain

data class PayLimits(
    val perPaymentPaise: Long,
    val dailyPaise: Long,
    val biometricAbovePaise: Long
)

sealed class PayDecision {
    data class Allowed(val needsBiometric: Boolean) : PayDecision()
    data class Blocked(val reason: String) : PayDecision()
}

object PaymentRules {
    fun evaluate(
        limits: PayLimits,
        payeeWhitelisted: Boolean,
        amountPaise: Long,
        todayInitiatedPaise: Long
    ): PayDecision = when {
        amountPaise <= 0 -> PayDecision.Blocked("Amount sahi nahi hai.")
        !payeeWhitelisted -> PayDecision.Blocked("Ye payee saved/whitelist mein nahi hai.")
        amountPaise > limits.perPaymentPaise ->
            PayDecision.Blocked("Ek payment ki limit ₹${Money.rupees(limits.perPaymentPaise)} hai.")
        amountPaise > limits.dailyPaise || todayInitiatedPaise > limits.dailyPaise - amountPaise ->
            PayDecision.Blocked("Aaj ki limit ₹${Money.rupees(limits.dailyPaise)} poori ho jayegi.")
        else -> PayDecision.Allowed(needsBiometric = amountPaise > limits.biometricAbovePaise)
    }
}
