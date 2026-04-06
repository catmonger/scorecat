package codeberg.bmonty.scorecat.data.local.api.db

import androidx.room.*

/**
 * Room DAO for StageEntity.
 * This interface is annotated with @Dao so Room can generate the implementation.
 */
@Dao
interface StageDaoApi {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStage(stage: StageEntity): Long

    @Query("UPDATE stages SET name = :name, type = :type, numberOfTargets = :numberOfTargets WHERE id = :id")
    suspend fun updateStage(
        id: String,
        name: String,
        type: String,
        numberOfTargets: Int
    ): Int

    @Query("DELETE FROM stages WHERE id = :id")
    suspend fun deleteStage(id: String): Int

    @Query("SELECT * FROM stages")
    fun getAllStages(): List<StageEntity>

    @Query("SELECT * FROM stages WHERE id = :id")
    fun getStageById(id: String): StageEntity?

    @Query("SELECT name FROM stages WHERE type = :type")
    fun getStageNamesByType(type: String): List<String>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTargets(targets: List<TargetEntity>)

    @Query("DELETE FROM targets WHERE stageId = :stageId")
    suspend fun deleteTargetsByStageId(stageId: String): Int

    @Transaction
    @Query("SELECT * FROM stages")
    @Relation(
        parentColumn = "id",
        entityColumn = "stageId",
        entity = TargetEntity::class
    )
    fun getAllStagesWithTargets(): List<StageWithTargets>
}
