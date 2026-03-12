package codeberg.bmonty.scorecat.data.local.api

import codeberg.bmonty.scorecat.data.api.Score

interface ScoreLocalSource {
    suspend fun getScores(): List<Score>
    suspend fun getScoresForCompetitor(competitorId: String): List<Score>
    suspend fun getScoresForStage(stageId: String): List<Score>
    suspend fun addScore(score: Score)
    suspend fun modifyScore(score: Score)
    suspend fun deleteScore(id: String)
}
