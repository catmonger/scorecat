package codeberg.bmonty.scorecat.data.local.api

import codeberg.bmonty.scorecat.data.api.Competitor

interface CompetitorLocalSource {
    suspend fun getCompetitors(): List<Competitor>
    suspend fun addCompetitor(competitor: Competitor)
    suspend fun modifyCompetitor(competitor: Competitor)
    suspend fun deleteCompetitor(id: String)
}
