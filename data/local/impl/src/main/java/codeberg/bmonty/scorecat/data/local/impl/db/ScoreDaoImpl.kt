package codeberg.bmonty.scorecat.data.local.impl.db

import androidx.room.*
import codeberg.bmonty.scorecat.data.local.api.db.ScoreEntity

/**
 * Room DAO for ScoreEntity.
 * This is a concrete class with @Dao annotation for Room code generation.
 * Note: We don't use @Relation here because ScoreWithDetails is defined in :data:local:api
 * and KSP cannot process it properly. Instead, we fetch raw ScoreEntity data and join
 * in the LocalSourceImpl layer.
 */
@Dao
interface ScoreDaoImpl {

    @Query("SELECT * FROM scores")
    suspend fun getAllScores(): List<ScoreEntity>

    @Query("SELECT * FROM scores WHERE competitorId = :competitorId")
    suspend fun getScoresForCompetitor(competitorId: String): List<ScoreEntity>

    @Query("SELECT * FROM scores WHERE stageId = :stageId")
    suspend fun getScoresForStage(stageId: String): List<ScoreEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertScore(score: ScoreEntity): Long

    @Query("DELETE FROM scores WHERE id = :id")
    suspend fun deleteScore(id: String): Int
}