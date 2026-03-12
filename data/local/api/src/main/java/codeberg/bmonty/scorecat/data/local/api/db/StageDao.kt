package codeberg.bmonty.scorecat.data.local.api.db

/**
 * Room DAO interface for StageEntity.
 * Note: This interface is designed to work with Room's KSP processor.
 * The actual implementation is in :data:local:impl.
 */
interface StageDao {
    fun getAllStagesWithTargets(): Any // Returns StageWithTargets (Room DTO)
    fun insertStage(stage: StageEntity): Long
    fun insertTargets(targets: List<TargetEntity>): List<Long>
    fun deleteStage(stageId: String): Int
    fun getStageNamesByType(stageType: codeberg.bmonty.scorecat.data.api.StageType): List<String>
}