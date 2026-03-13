package codeberg.bmonty.scorecat.data.local.api.db

/**
 * Interface defining the contract for Competitor DAO operations.
 * This interface is used as a type definition only - it is NOT a Room DAO.
 * The actual Room DAO implementation with @Dao annotation is in :data:local:impl.
 */
interface CompetitorDaoApi {
    fun getAllCompetitors(): List<CompetitorEntity>
    fun insertCompetitor(competitor: CompetitorEntity): Long
    fun deleteCompetitor(id: String): Int
}