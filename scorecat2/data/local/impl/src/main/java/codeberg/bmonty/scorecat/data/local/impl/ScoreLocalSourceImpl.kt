package codeberg.bmonty.scorecat.data.local.impl

import codeberg.bmonty.scorecat.data.api.Score
import codeberg.bmonty.scorecat.data.local.api.ScoreLocalSource
import codeberg.bmonty.scorecat.data.local.api.db.CompetitorDaoApi
import codeberg.bmonty.scorecat.data.local.api.db.CompetitorEntity
import codeberg.bmonty.scorecat.data.local.api.db.ScoreDaoApi
import codeberg.bmonty.scorecat.data.local.api.db.ScoreEntity
import codeberg.bmonty.scorecat.data.local.api.db.StageDaoApi
import codeberg.bmonty.scorecat.data.local.api.db.StageEntity
import javax.inject.Inject

class ScoreLocalSourceImpl @Inject constructor(
    private val scoreDao: ScoreDaoApi,
    private val competitorDao: CompetitorDaoApi,
    private val stageDao: StageDaoApi
) : ScoreLocalSource {

    override suspend fun getScores(): List<Score> {
        val scores = scoreDao.getAllScores()
        val competitors = competitorDao.getAllCompetitors().associateBy { it.id }
        val stages = stageDao.getAllStages().associateBy { it.id }
        
        return scores.map { it.toDomain(competitors, stages) }
    }

    override suspend fun getScoresForCompetitor(competitorId: String): List<Score> {
        val scores = scoreDao.getScoresForCompetitor(competitorId)
        val competitors = competitorDao.getAllCompetitors().associateBy { it.id }
        val stages = stageDao.getAllStages().associateBy { it.id }
        
        return scores.map { it.toDomain(competitors, stages) }
    }

    override suspend fun getScoresForStage(stageId: String): List<Score> {
        val scores = scoreDao.getScoresForStage(stageId)
        val competitors = competitorDao.getAllCompetitors().associateBy { it.id }
        val stages = stageDao.getAllStages().associateBy { it.id }
        
        return scores.map { it.toDomain(competitors, stages) }
    }

    override suspend fun addScore(score: Score) {
        scoreDao.insertScore(score.toEntity())
    }

    override suspend fun modifyScore(score: Score) {
        scoreDao.insertScore(score.toEntity())
    }

    override suspend fun deleteScore(id: String) {
        scoreDao.deleteScore(id)
    }
}