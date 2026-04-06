package codeberg.bmonty.scorecat.data.local.api.db

/**
 * Represents a score with related competitor and stage entities.
 * Used for Room queries that join scores with competitors and stages.
 */
data class ScoreWithDetails(
    val scoreEntity: ScoreEntity,
    val competitorEntity: CompetitorEntity,
    val stageEntity: StageEntity
)