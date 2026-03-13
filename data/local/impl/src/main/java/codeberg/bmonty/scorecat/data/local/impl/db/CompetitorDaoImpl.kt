package codeberg.bmonty.scorecat.data.local.impl.db

import androidx.room.*
import codeberg.bmonty.scorecat.data.local.api.db.CompetitorEntity

/**
 * Room DAO for CompetitorEntity.
 * This interface uses Room annotations for code generation.
 */
@Dao
interface CompetitorDaoImpl {

    @Query("SELECT * FROM competitor")
    suspend fun getAllCompetitors(): List<CompetitorEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCompetitor(competitor: CompetitorEntity): Long

    @Query("DELETE FROM competitor WHERE id = :id")
    suspend fun deleteCompetitor(id: String): Int
}