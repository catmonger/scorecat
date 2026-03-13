package codeberg.bmonty.scorecat.data.local.api.db

import androidx.room.*

/**
 * Room DAO for ScoreEntity.
 * This interface is annotated with @Dao so Room can generate the implementation.
 */
@Dao
interface ScoreDaoApi {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertScore(score: ScoreEntity): Long

    @Query("DELETE FROM scores WHERE id = :id")
    suspend fun deleteScore(id: String): Int

    @Query("SELECT * FROM scores")
    fun getAllScores(): List<ScoreEntity>

    @Query("SELECT * FROM scores WHERE competitorId = :competitorId")
    fun getScoresForCompetitor(competitorId: String): List<ScoreEntity>

    @Query("SELECT * FROM scores WHERE stageId = :stageId")
    fun getScoresForStage(stageId: String): List<ScoreEntity>
}