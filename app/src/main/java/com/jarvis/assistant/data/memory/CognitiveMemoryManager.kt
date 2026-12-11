package com.jarvis.assistant.data.memory

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

class CognitiveMemoryManager(private val repository: MemoryRepository) {
    private val audit = mutableListOf<MemoryAuditEntry>()
    private val _auditHistory = MutableStateFlow<List<MemoryAuditEntry>>(emptyList())
    val auditHistory: StateFlow<List<MemoryAuditEntry>> = _auditHistory.asStateFlow()

    suspend fun remember(
        text: String,
        layer: MemoryLayer,
        importance: MemoryImportance,
        source: String,
        confidence: Float = 0.85f
    ): Long? {
        val clean = text.trim()
        if (clean.isBlank() || clean.length > 20_000) return null
        if (containsSensitiveCredential(clean)) {
            recordAudit("REJECTED", "", "Sensitive credential material was not stored.")
            return null
        }

        val normalizedKey = "cognitive:${layer.name.lowercase(Locale.ROOT)}:${clean.take(60).lowercase(Locale.ROOT).replace(Regex("\\s+"), "_")}"
        val existing = repository.searchMemories(normalizedKey).firstOrNull()
        val entityId = if (existing != null) {
            repository.updateMemory(existing.copy(
                category = layer.category,
                key = normalizedKey,
                value = "$importance:${confidence.coerceIn(0f, 1f)}:$source:$clean",
                rawText = clean,
                timestamp = System.currentTimeMillis()
            ))
            recordAudit("UPDATED", normalizedKey, "Existing memory was consolidated.")
            existing.id
        } else {
            val id = repository.saveMemory(
                rawText = clean,
                category = layer.category,
                key = normalizedKey,
                value = "$importance:${confidence.coerceIn(0f, 1f)}:$source:$clean"
            )
            recordAudit("CREATED", normalizedKey, "Memory saved with $importance importance.")
            id
        }
        return entityId
    }

    suspend fun retrieve(query: String, limit: Int = 12): List<CognitiveMemoryRecord> {
        val clean = query.trim()
        if (clean.isBlank()) return emptyList()
        return repository.searchMemories(clean)
            .asSequence()
            .filter { it.category in MemoryLayer.values().map(MemoryLayer::category) }
            .mapNotNull(::toRecord)
            .sortedWith(compareByDescending<CognitiveMemoryRecord> { it.importance.rank }
                .thenByDescending { it.confidence }
                .thenByDescending { it.timestamp })
            .take(limit.coerceIn(1, 50))
            .toList()
    }

    suspend fun deleteById(id: Long) {
        repository.deleteMemoryById(id)
        recordAudit("DELETED", id.toString(), "User-controlled memory deletion.")
    }

    private fun toRecord(entity: MemoryEntity): CognitiveMemoryRecord? {
        val layer = MemoryLayer.values().firstOrNull { it.category == entity.category } ?: return null
        val parts = entity.value.split(":", limit = 4)
        val importance = MemoryImportance.values().firstOrNull {
            it.name.equals(parts.getOrNull(0).orEmpty(), ignoreCase = true)
        } ?: MemoryImportance.MEDIUM
        val confidence = parts.getOrNull(1)?.toFloatOrNull()?.coerceIn(0f, 1f) ?: 0.7f
        val source = parts.getOrNull(2).orEmpty().ifBlank { "unknown" }
        return CognitiveMemoryRecord(
            entityId = entity.id,
            layer = layer,
            importance = importance,
            text = entity.rawText,
            confidence = confidence,
            source = source,
            timestamp = entity.timestamp
        )
    }

    private fun recordAudit(action: String, key: String, detail: String) {
        audit.add(0, MemoryAuditEntry(action, key, detail))
        if (audit.size > 200) audit.removeAt(audit.lastIndex)
        _auditHistory.value = audit.toList()
    }

    private fun containsSensitiveCredential(text: String): Boolean {
        val lower = text.lowercase(Locale.ROOT)
        return lower.contains("password") ||
            lower.contains("otp") ||
            lower.contains("api key") ||
            lower.contains("api_key") ||
            lower.contains("secret") ||
            lower.contains("credit card") ||
            lower.contains("cvv")
    }
}
