package codeberg.bmonty.scorecat.data.local.impl.db

import androidx.room.Embedded
import androidx.room.Relation
import codeberg.bmonty.scorecat.data.local.api.db.CompetitorEntity
import codeberg.bmonty.scorecat.data.local.api.db.ScoreEntity
import codeberg.bmonty.scorecat.data.local.api.db.StageEntity

data class ScoreWithDetails(
    @Embedded val score: ScoreEntity,
    @Relation(
        parentColumn = "competitorId",
        entityColumn = "id"
    )
    val competitor: CompetitorEntity,
    @Relation(
        parentColumn = "stageId",
        entityColumn = "id",
        entity = StageEntity::class
    )
    val stageWithTargets: StageWithTargets
)
