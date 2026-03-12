package codeberg.bmonty.scorecat.data.local.impl.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import codeberg.bmonty.scorecat.data.local.api.db.CompetitorDao
import codeberg.bmonty.scorecat.data.local.api.db.CompetitorEntity

@Dao
interface CompetitorDaoImpl : CompetitorDao {

    @Query("SELECT * FROM competitors")
    override fun getAllCompetitors(): List<CompetitorEntity> {
        return queryAllCompetitors()
    }

    abstract fun queryAllCompetitors(): List<CompetitorEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    override fun insertCompetitor(competitor: CompetitorEntity): Long {
        return insertCompetitorInternal(competitor)
    }

    abstract fun insertCompetitorInternal(competitor: CompetitorEntity): Long

    @Query("DELETE FROM competitors WHERE id = :id")
    override fun deleteCompetitor(id: String): Int {
        return deleteCompetitorInternal(id)
    }

    abstract fun deleteCompetitorInternal(id: String): Int
}