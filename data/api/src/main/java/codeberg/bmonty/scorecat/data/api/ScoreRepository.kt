package codeberg.bmonty.scorecat.data.api

interface ScoreRepository {
    suspend fun getScores(): List<Score>
    suspend fun getScoresForCompetitor(competitorId: String): List<Score>
    suspend fun getScoresForStage(stageId: String): List<Score>
    suspend fun addScore(score: Score)
    suspend fun modifyScore(score: Score)
    suspend fun deleteScore(id: String)
}
