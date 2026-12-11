package com.jarvis.assistant.data.memory

enum class MemoryLayer(val category: String) {
    WORKING(MemoryEntity.CATEGORY_WORKING),
    EPISODIC(MemoryEntity.CATEGORY_EPISODIC),
    SEMANTIC(MemoryEntity.CATEGORY_SEMANTIC),
    PROCEDURAL(MemoryEntity.CATEGORY_PROCEDURAL)
}

enum class MemoryImportance(val rank: Int) {
    LOW(1),
    MEDIUM(2),
    HIGH(3),
    CRITICAL(4)
}

data class CognitiveMemoryRecord(
    val entityId: Long,
    val layer: MemoryLayer,
    val importance: MemoryImportance,
    val text: String,
    val confidence: Float,
    val source: String,
    val timestamp: Long
)

data class MemoryAuditEntry(
    val action: String,
    val memoryKey: String,
    val detail: String,
    val timestamp: Long = System.currentTimeMillis()
)
