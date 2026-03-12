package codeberg.bmonty.scorecat.data.local.api.db

/**
 * Room DAO interface for ScoreEntity.
 * Note: This interface is designed to work with Room's KSP processor.
 * The actual implementation is in :data:local:impl.
 */
interface ScoreDao {
    fun getAllScores(): Any // Returns List<ScoreWithDetails> (Room DTO)
    fun getScoresForCompetitor(competitorId: String): Any // Returns List<ScoreWithDetails> (Room DTO)
    fun getScoresForStage(stageId: String): Any // Returns List<ScoreWithDetails> (Room DTO)
    suspend fun insertScore(score: ScoreEntity): Long
    suspend fun deleteScore(id: String): Int
}
