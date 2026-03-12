package codeberg.bmonty.scorecat.data.local.api.db

/**
 * Room DAO interface for CompetitorEntity.
 * Note: This interface is designed to work with Room's KSP processor.
 * The actual implementation is in :data:local:impl.
 */
interface CompetitorDao {
    fun getAllCompetitors(): List<CompetitorEntity>
    fun insertCompetitor(competitor: CompetitorEntity): Long
    fun deleteCompetitor(id: String): Int
}