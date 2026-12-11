package com.hope.shared.audit

data class AuditEvent(
    val eventId: String,
    val userId: String,
    val deviceId: String?,
    val eventType: String,
    val occurredAtEpochMillis: Long,
    val outcomeCode: String,
    val verified: Boolean
)
