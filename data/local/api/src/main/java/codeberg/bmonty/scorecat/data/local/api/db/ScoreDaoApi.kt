package codeberg.bmonty.scorecat.data.local.api.db

/**
 * Interface defining the contract for Score DAO operations.
 * This interface is used as a type definition only - it is NOT a Room DAO.
 * The actual Room DAO implementation with @Dao annotation is in :data:local:impl.
 */
interface ScoreDaoApi {
    fun getAllScores(): ScoreWithDetailsList
    fun getScoresForCompetitor(competitorId: String): ScoreWithDetailsList
    fun getScoresForStage(stageId: String): ScoreWithDetailsList
    suspend fun insertScore(score: ScoreEntity): Long
    suspend fun deleteScore(id: String): Int
}