package codeberg.bmonty.scorecat.data.local.impl.db

import androidx.room.*
import codeberg.bmonty.scorecat.data.api.StageType
import codeberg.bmonty.scorecat.data.local.api.db.StageEntity
import codeberg.bmonty.scorecat.data.local.api.db.TargetEntity

/**
 * Room DAO for StageEntity.
 * This interface uses Room annotations for code generation.
 * Note: We don't use @Relation with StageWithTargets because KSP cannot process
 * it properly. Instead, we fetch stages and targets separately and join in the
 * LocalSourceImpl layer.
 */
@Dao
interface StageDaoImpl {

    @Query("SELECT * FROM stages")
    suspend fun getAllStages(): List<StageEntity>

    @Query("SELECT * FROM targets WHERE stageId = :stageId")
    suspend fun getTargetsForStage(stageId: String): List<TargetEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStage(stage: StageEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTargets(targets: List<TargetEntity>): List<Long>

    @Query("DELETE FROM stages WHERE id = :stageId")
    suspend fun deleteStage(stageId: String): Int

    @Query("SELECT name FROM stages WHERE type = :stageType")
    suspend fun getStageNamesByType(stageType: StageType): List<String>
}