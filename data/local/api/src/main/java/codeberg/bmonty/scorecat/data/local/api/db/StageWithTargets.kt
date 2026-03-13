package codeberg.bmonty.scorecat.data.local.api.db

/**
 * Represents a stage with related target entities.
 * Used for Room queries that join stages with their targets.
 */
data class StageWithTargets(
    val stage: StageEntity,
    val targets: List<TargetEntity>
)