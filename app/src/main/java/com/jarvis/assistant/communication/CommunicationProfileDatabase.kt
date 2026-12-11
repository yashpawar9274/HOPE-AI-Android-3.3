package com.jarvis.assistant.communication

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow
import java.util.Locale

@Entity(tableName = "hope_communication_profiles_local")
data class SavedCommunicationProfile(
    @PrimaryKey val profileKey: String,
    val profileType: String,
    val displayName: String,
    val relationshipCategory: String?,
    val detectedLanguage: String,
    val averageWordsPerMessage: Double,
    val emojiCount: Int,
    val formality: String,
    val humorSignals: Int,
    val commonPhrasesJson: String,
    val confirmedAt: Long
)

@Dao
interface CommunicationProfileDao {
    @Query("SELECT * FROM hope_communication_profiles_local ORDER BY profileType, displayName COLLATE NOCASE")
    fun observeProfiles(): Flow<List<SavedCommunicationProfile>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveProfiles(profiles: List<SavedCommunicationProfile>)

    @Query("DELETE FROM hope_communication_profiles_local")
    suspend fun deleteAllProfiles()
}

@Database(entities = [SavedCommunicationProfile::class], version = 1, exportSchema = false)
abstract class CommunicationProfileDatabase : RoomDatabase() {
    abstract fun profileDao(): CommunicationProfileDao

    companion object {
        @Volatile
        private var instance: CommunicationProfileDatabase? = null

        fun getInstance(context: Context): CommunicationProfileDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    CommunicationProfileDatabase::class.java,
                    "hope_communication_profiles.db"
                ).build().also { instance = it }
            }
    }
}

class CommunicationProfileRepository(private val dao: CommunicationProfileDao) {
    val profiles: Flow<List<SavedCommunicationProfile>> = dao.observeProfiles()

    suspend fun saveConfirmed(proposal: com.jarvis.assistant.autoreply.CommunicationProfileProposal) {
        val confirmedAt = System.currentTimeMillis()
        val saved = buildList {
            proposal.userProfile?.let { profile ->
                add(profile.toEntity("USER", "user", confirmedAt))
            }
            proposal.contactProfiles.forEach { profile ->
                add(
                    SavedCommunicationProfile(
                        profileKey = "contact:${profile.displayName.normalizedProfileName()}",
                        profileType = "CONTACT",
                        displayName = profile.displayName,
                        relationshipCategory = null,
                        detectedLanguage = profile.summary.detectedLanguage,
                        averageWordsPerMessage = profile.summary.averageWordsPerMessage,
                        emojiCount = profile.summary.emojiCount,
                        formality = profile.summary.formality,
                        humorSignals = profile.summary.humorSignals,
                        commonPhrasesJson = com.google.gson.Gson().toJson(profile.summary.commonPhrases),
                        confirmedAt = confirmedAt
                    )
                )
            }
        }
        require(saved.isNotEmpty()) { "No communication profiles were found to confirm." }
        dao.saveProfiles(saved)
    }

    suspend fun deleteAll() = dao.deleteAllProfiles()

    private fun com.jarvis.assistant.autoreply.UserCommunicationProfile.toEntity(
        type: String,
        keyPrefix: String,
        confirmedAt: Long
    ) = SavedCommunicationProfile(
        profileKey = "$keyPrefix:${displayName.normalizedProfileName()}",
        profileType = type,
        displayName = displayName,
        relationshipCategory = null,
        detectedLanguage = summary.detectedLanguage,
        averageWordsPerMessage = summary.averageWordsPerMessage,
        emojiCount = summary.emojiCount,
        formality = summary.formality,
        humorSignals = summary.humorSignals,
        commonPhrasesJson = com.google.gson.Gson().toJson(summary.commonPhrases),
        confirmedAt = confirmedAt
    )

    private fun String.normalizedProfileName(): String =
        trim().lowercase(Locale.ROOT).replace(Regex("""\s+"""), "_")
}
