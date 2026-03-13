package codeberg.bmonty.scorecat.data.local.api.db

/**
 * Data class for holding a ScoreEntity and its related StageEntity.
 * This class is used by ScoreDaoImpl in the :data:local:impl module.
 * Note: Room annotations are applied in the impl module's DAO queries, not in this DTO.
 */
data class ScoreWithDetails(
    val score: ScoreEntity,
    val stage: StageEntity
)

/**
 * Type alias for List<ScoreWithDetails> to simplify DAO return types.
 */
typealias ScoreWithDetailsList = List<ScoreWithDetails>