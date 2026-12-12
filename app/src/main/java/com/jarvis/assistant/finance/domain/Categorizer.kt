package com.jarvis.assistant.finance.domain

object Categorizer {
    private val rules = listOf(
        "Khana" to listOf("swiggy", "zomato", "dominos", "mcdonald", "kfc", "restaurant", "cafe", "pizza", "food"),
        "Grocery" to listOf("bigbasket", "blinkit", "zepto", "dmart", "instamart", "grocery", "kirana"),
        "Travel" to listOf("uber", "ola", "rapido", "irctc", "redbus", "metro", "petrol", "fuel", "hpcl", "bpcl", "indianoil"),
        "Bills" to listOf("electricity", "mseb", "airtel", "jio", "vodafone", "recharge", "broadband", "insurance", "lic", "bill"),
        "Shopping" to listOf("amazon", "flipkart", "myntra", "ajio", "meesho"),
        "Entertainment" to listOf("netflix", "hotstar", "spotify", "bookmyshow", "youtube"),
        "Health" to listOf("pharmacy", "apollo", "medplus", "hospital", "clinic", "1mg")
    )

    fun categorize(party: String?, isCredit: Boolean): String {
        if (isCredit) return "Income"
        val p = party?.lowercase() ?: return "Other"
        for ((cat, words) in rules) if (words.any { p.contains(it) }) return cat
        return "Other"
    }
}
