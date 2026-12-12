package com.jarvis.assistant.finance

import com.jarvis.assistant.finance.domain.*
import org.junit.Assert.*
import org.junit.Test
import java.time.ZoneId

class SmsParserTest {
    @Test fun hdfcDebitUpi() {
        val p = SmsParser.parse("Sent Rs.250.00 from HDFC Bank A/c XX1234 to SWIGGY on 12-12-26. UPI Ref No 634512345678. Avl Bal Rs.12,340.50")!!
        assertEquals(25000L, p.amountPaise)
        assertFalse(p.isCredit)
        assertEquals("1234", p.last4)
        assertEquals("SWIGGY", p.counterparty)
        assertEquals("634512345678", p.refNo)
        assertEquals(1234050L, p.balancePaise)
    }

    @Test fun creditWithBalance() {
        val p = SmsParser.parse("Rs 5,000.00 credited to a/c XXXXXX5678 on 12-12-26 from RAHUL SHARMA (UPI Ref 998877665544). Available Bal: Rs 20,000.00")!!
        assertEquals(500000L, p.amountPaise)
        assertTrue(p.isCredit)
        assertEquals("5678", p.last4)
        assertEquals("RAHUL SHARMA", p.counterparty)
        assertEquals("998877665544", p.refNo)
        assertEquals(2000000L, p.balancePaise)
    }

    @Test fun vpaDebitWithBracket() {
        val p = SmsParser.parse("INR 120.00 debited from A/c *4321 on 12Dec26 to VPA zomato@icici (UPI Ref 123456789012)")!!
        assertEquals(12000L, p.amountPaise)
        assertFalse(p.isCredit)
        assertEquals("zomato@icici", p.counterparty)
        assertEquals("4321", p.last4)
    }

    @Test fun otpIgnored() {
        assertNull(SmsParser.parse("123456 is your OTP for transaction of Rs.500. Do not share."))
    }

    @Test fun futureAndFailedIgnored() {
        assertNull(SmsParser.parse("Rs 999 will be debited from your a/c on 15th for EMI."))
        assertNull(SmsParser.parse("Your UPI payment of Rs 500 to Rahul has failed."))
    }

    @Test fun nonFinancialIgnored() {
        assertNull(SmsParser.parse("Hi, kal milte hain 5 baje. Bring lunch."))
    }

    @Test fun gpayNotificationPaid() {
        val p = SmsParser.parse("Payment successful. Paid ₹500 to Swiggy")!!
        assertFalse(p.isCredit)
        assertEquals(50000L, p.amountPaise)
        assertEquals("Swiggy", p.counterparty)
    }

    @Test fun gpayNotificationPaidYou() {
        val p = SmsParser.parse("Rahul paid you ₹200")!!
        assertTrue(p.isCredit)
        assertEquals(20000L, p.amountPaise)
        assertEquals("Rahul", p.counterparty)
    }

    @Test fun phonepeReceived() {
        val p = SmsParser.parse("Received ₹1,200 from Amit Kumar")!!
        assertTrue(p.isCredit)
        assertEquals(120000L, p.amountPaise)
        assertEquals("Amit Kumar", p.counterparty)
    }
}

class MoneyTest {
    @Test fun parseAndFormat() {
        assertEquals(123450L, Money.parseToPaise("1,234.50"))
        assertNull(Money.parseToPaise("abc"))
        assertNull(Money.parseToPaise("92233720368547758.08"))
        assertEquals("500", Money.rupees(50000))
        assertEquals("123.05", Money.rupees(12305))
        assertEquals("500.00", Money.fixed2(50000))
    }
}

class ReportTest {
    private val z = ZoneId.of("Asia/Kolkata")
    private val now = java.time.ZonedDateTime.of(2026, 12, 12, 15, 0, 0, 0, z).toInstant().toEpochMilli()
    private fun t(daysAgo: Long, amt: Long, credit: Boolean, party: String?, cat: String) =
        Txn(0, amt, credit, party, cat, now - daysAgo * 86_400_000L, 1)

    private val data = listOf(
        t(0, 25000, false, "Swiggy", "Khana"),
        t(0, 10000, false, "Zomato", "Khana"),
        t(0, 500000, true, "Rahul", "Income"),
        t(1, 70000, false, "Amazon", "Shopping"),
        t(40, 99999, false, "Old", "Other")
    )

    @Test fun todayReport() {
        val r = ReportCalc.build(Periods.today(now, z), data)
        assertEquals(35000L, r.expensePaise)
        assertEquals(500000L, r.incomePaise)
        assertEquals("Khana", r.byCategory.first().first)
        assertEquals(3, r.count)
    }

    @Test fun monthExcludesOld() {
        val r = ReportCalc.build(Periods.thisMonth(now, z), data)
        assertEquals(105000L, r.expensePaise)
    }

    @Test fun assistantQuestions() {
        val i = FinanceAssistant.interpret("aaj kitna kharch hua?")!!
        assertEquals(Metric.SPENT, i.metric)
        assertEquals("today", i.periodKey)
        assertTrue(FinanceAssistant.respond(i, data, emptyList(), now, z).contains("₹350"))
        val b = FinanceAssistant.interpret("mera balance kitna hai")!!
        assertEquals(Metric.BALANCE, b.metric)
        assertNull(FinanceAssistant.interpret("mausam kaisa hai"))
    }
}

class PaymentRulesTest {
    private val lim = PayLimits(perPaymentPaise = 50000, dailyPaise = 200000, biometricAbovePaise = 100000)

    @Test fun blocksUnknownPayee() {
        assertTrue(PaymentRules.evaluate(lim, false, 10000, 0) is PayDecision.Blocked)
    }
    @Test fun blocksOverPerPayment() {
        assertTrue(PaymentRules.evaluate(lim, true, 60000, 0) is PayDecision.Blocked)
    }
    @Test fun blocksOverDaily() {
        assertTrue(PaymentRules.evaluate(lim, true, 30000, 190000) is PayDecision.Blocked)
    }
    @Test fun allowsNormal() {
        val d = PaymentRules.evaluate(lim, true, 20000, 0)
        assertEquals(PayDecision.Allowed(false), d)
    }
    @Test fun biometricForBigger() {
        val big = PayLimits(500000, 1000000, 100000)
        assertEquals(PayDecision.Allowed(true), PaymentRules.evaluate(big, true, 200000, 0))
    }
    @Test fun blocksZero() {
        assertTrue(PaymentRules.evaluate(lim, true, 0, 0) is PayDecision.Blocked)
    }
    @Test fun blocksOverflowingDailyTotal() {
        val maxLimits = PayLimits(Long.MAX_VALUE, Long.MAX_VALUE, 0)
        assertTrue(PaymentRules.evaluate(maxLimits, true, Long.MAX_VALUE, 1) is PayDecision.Blocked)
    }
}

class AgentGuardTest {
    @Test fun payNeverAllowed() {
        val g = AgentRunGuard()
        assertTrue(g.check(AgentAction.PAY, Origin.USER, userConfirmed = true) is GateResult.Deny)
    }
    @Test fun highRiskNeedsConfirm() {
        val g = AgentRunGuard()
        assertEquals(GateResult.NeedsUserConfirm, g.check(AgentAction.SEND_MAIL))
        assertEquals(GateResult.Allow, g.check(AgentAction.SEND_MAIL, userConfirmed = true))
    }
    @Test fun injectionFromReadContentBlocked() {
        val g = AgentRunGuard()
        assertEquals(GateResult.Allow, g.check(AgentAction.READ_MAIL))
        g.readUntrusted()
        assertTrue(g.check(AgentAction.SEND_WHATSAPP) is GateResult.Deny)
        assertEquals(GateResult.NeedsUserConfirm, g.check(AgentAction.PREPARE_PAYMENT))
    }
    @Test fun stepLimit() {
        val g = AgentRunGuard(maxSteps = 3)
        repeat(3) { assertEquals(GateResult.Allow, g.check(AgentAction.SPEAK)) }
        assertTrue(g.check(AgentAction.SPEAK) is GateResult.Deny)
    }
}

class SpeechTest {
    @Test fun creditMessage() {
        val s = Speech.payment(true, 50000, "Rahul", "1234", 1234000, false, false)
        assertTrue(s.contains("500 रुपये आए"))
        assertTrue(s.contains("Rahul"))
        assertTrue(s.contains("बैलेंस 12340"))
    }
    @Test fun bigNewDebitWarns() {
        val s = Speech.payment(false, 500000, "XYZ", null, null, true, true)
        assertTrue(s.contains("बड़ा भुगतान"))
        assertTrue(s.contains("नया रिसीवर"))
    }
    @Test fun quietHours() {
        assertTrue(QuietHours.contains(23, 23, 7))
        assertTrue(QuietHours.contains(2, 23, 7))
        assertFalse(QuietHours.contains(12, 23, 7))
        assertFalse(QuietHours.contains(5, 9, 9))
    }
}
