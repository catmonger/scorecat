package codeberg.bmonty.scorecat.data.local.api.db

import androidx.room.*

/**
 * Room DAO for CompetitorEntity.
 * This interface is annotated with @Dao so Room can generate the implementation.
 */
@Dao
interface CompetitorDaoApi {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCompetitor(competitor: CompetitorEntity): Long

    @Query("UPDATE competitors SET name = :name WHERE id = :id")
    suspend fun updateCompetitorName(id: String, name: String): Int

    @Query("DELETE FROM competitors WHERE id = :id")
    suspend fun deleteCompetitor(id: String): Int

    @Query("SELECT * FROM competitors")
    fun getAllCompetitors(): List<CompetitorEntity>

    @Query("SELECT * FROM competitors WHERE id = :id")
    fun getCompetitorById(id: String): CompetitorEntity?
}
