package com.hope.shared.memory

data class AuthorizedMemory(
    val memoryId: String,
    val content: String,
    val sourceType: String,
    val sourceReference: String?,
    val updatedAtEpochMillis: Long,
    val revision: Long,
    val requiresReview: Boolean
)

data class MemoryAccessRequest(
    val requestId: String,
    val query: String,
    val includeConversationHistory: Boolean
)
