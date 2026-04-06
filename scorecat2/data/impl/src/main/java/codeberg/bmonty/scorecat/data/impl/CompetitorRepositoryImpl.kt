package codeberg.bmonty.scorecat.data.impl

import codeberg.bmonty.scorecat.data.api.Competitor
import codeberg.bmonty.scorecat.data.api.CompetitorRepository
import codeberg.bmonty.scorecat.data.local.api.CompetitorLocalSource
import javax.inject.Inject

class CompetitorRepositoryImpl @Inject constructor(
    private val localSource: CompetitorLocalSource
) : CompetitorRepository {

    override suspend fun getCompetitors(): List<Competitor> {
        return localSource.getCompetitors()
    }

    override suspend fun addCompetitor(competitor: Competitor) {
        localSource.addCompetitor(competitor)
    }

    override suspend fun modifyCompetitor(competitor: Competitor) {
        localSource.modifyCompetitor(competitor)
    }

    override suspend fun deleteCompetitor(id: String) {
        localSource.deleteCompetitor(id)
    }
}
