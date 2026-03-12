package codeberg.bmonty.scorecat.data.local.impl.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import codeberg.bmonty.scorecat.data.local.api.db.ScoreDao
import codeberg.bmonty.scorecat.data.local.api.db.ScoreEntity

@Dao
interface ScoreDaoImpl : ScoreDao {

    @Transaction
    @Query("SELECT * FROM scores")
    override fun getAllScores(): Any {
        return getAllScoresInternal()
    }

    private fun getAllScoresInternal(): List<ScoreWithDetails> {
        return queryAllScores()
    }

    @Transaction
    @Query("SELECT * FROM scores")
    abstract fun queryAllScores(): List<ScoreWithDetails>

    @Transaction
    @Query("SELECT * FROM scores WHERE competitorId = :competitorId")
    override fun getScoresForCompetitor(competitorId: String): Any {
        return getScoresForCompetitorInternal(competitorId)
    }

    private fun getScoresForCompetitorInternal(competitorId: String): List<ScoreWithDetails> {
        return queryScoresForCompetitor(competitorId)
    }

    @Transaction
    @Query("SELECT * FROM scores WHERE competitorId = :competitorId")
    abstract fun queryScoresForCompetitor(competitorId: String): List<ScoreWithDetails>

    @Transaction
    @Query("SELECT * FROM scores WHERE stageId = :stageId")
    override fun getScoresForStage(stageId: String): Any {
        return getScoresForStageInternal(stageId)
    }

    private fun getScoresForStageInternal(stageId: String): List<ScoreWithDetails> {
        return queryScoresForStage(stageId)
    }

    @Transaction
    @Query("SELECT * FROM scores WHERE stageId = :stageId")
    abstract fun queryScoresForStage(stageId: String): List<ScoreWithDetails>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    override suspend fun insertScore(score: ScoreEntity): Long {
        return insertScoreInternal(score)
    }

    abstract fun insertScoreInternal(score: ScoreEntity): Long

    @Query("DELETE FROM scores WHERE id = :id")
    override suspend fun deleteScore(id: String): Int {
        return deleteScoreInternal(id)
    }

    @Query("DELETE FROM scores WHERE id = :id")
    abstract fun deleteScoreInternal(id: String): Int
}
