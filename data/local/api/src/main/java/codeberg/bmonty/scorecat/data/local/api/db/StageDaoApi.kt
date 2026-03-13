package codeberg.bmonty.scorecat.data.local.api.db

/**
 * Interface defining the contract for Stage DAO operations.
 * This interface is used as a type definition only - it is NOT a Room DAO.
 * The actual Room DAO implementation with @Dao annotation is in :data:local:impl.
 */
interface StageDaoApi {
    fun getAllStagesWithTargets(): StageWithTargets
    fun insertStage(stage: StageEntity): Long
    fun insertTargets(targets: List<TargetEntity>): List<Long>
    fun deleteStage(stageId: String): Int
    fun getStageNamesByType(stageType: codeberg.bmonty.scorecat.data.api.StageType): List<String>
}