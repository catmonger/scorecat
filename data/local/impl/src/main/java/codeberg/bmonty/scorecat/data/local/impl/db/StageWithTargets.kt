package codeberg.bmonty.scorecat.data.local.impl.db

import androidx.room.Embedded
import androidx.room.Relation
import codeberg.bmonty.scorecat.data.local.api.db.StageEntity

data class StageWithTargets(
    @Embedded val stage: StageEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "stageId"
    )
    val targets: List<TargetEntity>
)