package codeberg.bmonty.scorecat.data.local.api.db

import androidx.room.Embedded
import androidx.room.Relation

/**
 * Room DTO for fetching a Stage with its related Targets.
 * Used in StageDao.getAllStagesWithTargets().
 */
data class StageWithTargets(
    @Embedded val stage: StageEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "stageId"
    )
    val targets: List<TargetEntity>
)