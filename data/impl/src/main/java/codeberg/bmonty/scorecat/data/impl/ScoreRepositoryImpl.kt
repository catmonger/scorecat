package codeberg.bmonty.scorecat.data.impl

import codeberg.bmonty.scorecat.data.api.Score
import codeberg.bmonty.scorecat.data.api.ScoreRepository
import codeberg.bmonty.scorecat.data.local.api.ScoreLocalSource
import javax.inject.Inject

class ScoreRepositoryImpl @Inject constructor(
    private val localSource: ScoreLocalSource
) : ScoreRepository {

    override suspend fun getScores(): List<Score> {
        return localSource.getScores()
    }

    override suspend fun getScoresForCompetitor(competitorId: String): List<Score> {
        return localSource.getScoresForCompetitor(competitorId)
    }

    override suspend fun getScoresForStage(stageId: String): List<Score> {
        return localSource.getScoresForStage(stageId)
    }

    override suspend fun addScore(score: Score) {
        localSource.addScore(score)
    }

    override suspend fun modifyScore(score: Score) {
        localSource.modifyScore(score)
    }

    override suspend fun deleteScore(id: String) {
        localSource.deleteScore(id)
    }
}
