package codeberg.bmonty.scorecat.data.api

interface CompetitorRepository {
    suspend fun getCompetitors(): List<Competitor>
    suspend fun addCompetitor(competitor: Competitor)
    suspend fun modifyCompetitor(competitor: Competitor)
    suspend fun deleteCompetitor(id: String)
}
