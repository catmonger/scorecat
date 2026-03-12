package codeberg.bmonty.scorecat.data.local.impl.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import codeberg.bmonty.scorecat.data.api.StageType
import codeberg.bmonty.scorecat.data.local.api.db.StageDao
import codeberg.bmonty.scorecat.data.local.api.db.StageEntity

@Dao
interface StageDaoImpl : StageDao {

    @Transaction
    @Query("SELECT * FROM stages")
    override fun getAllStagesWithTargets(): Any {
        return getAllStagesWithTargetsInternal()
    }

    private fun getAllStagesWithTargetsInternal(): List<StageWithTargets> {
        return queryAllStagesWithTargets()
    }

    @Transaction
    @Query("SELECT * FROM stages")
    abstract fun queryAllStagesWithTargets(): List<StageWithTargets>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    override fun insertStage(stage: StageEntity): Long {
        return insertStageInternal(stage)
    }

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    abstract fun insertStageInternal(stage: StageEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    override fun insertTargets(targets: List<TargetEntity>): List<Long> {
        return insertTargetsInternal(targets)
    }

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    abstract fun insertTargetsInternal(targets: List<TargetEntity>): List<Long>

    @Query("DELETE FROM stages WHERE id = :stageId")
    override fun deleteStage(stageId: String): Int {
        return deleteStageInternal(stageId)
    }

    @Query("DELETE FROM stages WHERE id = :stageId")
    abstract fun deleteStageInternal(stageId: String): Int

    @Query("SELECT name FROM stages WHERE type = :stageType")
    override fun getStageNamesByType(stageType: StageType): List<String> {
        return queryStageNamesByType(stageType)
    }

    @Query("SELECT name FROM stages WHERE type = :stageType")
    abstract fun queryStageNamesByType(stageType: StageType): List<String>
}