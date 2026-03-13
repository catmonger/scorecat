package codeberg.bmonty.scorecat.data.local.impl

import codeberg.bmonty.scorecat.data.api.Competitor
import codeberg.bmonty.scorecat.data.local.api.CompetitorLocalSource
import codeberg.bmonty.scorecat.data.local.api.db.CompetitorEntity
import codeberg.bmonty.scorecat.data.local.impl.db.CompetitorDaoImpl
import javax.inject.Inject

class CompetitorLocalSourceImpl @Inject constructor(
    private val competitorDao: CompetitorDaoImpl
) : CompetitorLocalSource {

    override suspend fun getCompetitors(): List<Competitor> {
        return competitorDao.getAllCompetitors().map { it.toDomain() }
    }

    override suspend fun addCompetitor(competitor: Competitor) {
        competitorDao.insertCompetitor(competitor.toEntity())
    }

    override suspend fun modifyCompetitor(competitor: Competitor) {
        competitorDao.insertCompetitor(competitor.toEntity())
    }

    override suspend fun deleteCompetitor(id: String) {
        competitorDao.deleteCompetitor(id)
    }

    private fun CompetitorEntity.toDomain(): Competitor = Competitor(
        id = id,
        name = name,
        power = power,
        competitorClass = competitorClass
    )

    private fun Competitor.toEntity(): CompetitorEntity = CompetitorEntity(
        id = id,
        name = name,
        power = power,
        competitorClass = competitorClass
    )
}