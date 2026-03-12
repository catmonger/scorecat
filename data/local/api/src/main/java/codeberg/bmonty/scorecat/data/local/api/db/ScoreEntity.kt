package codeberg.bmonty.scorecat.data.local.api.db

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "scores",
    foreignKeys = [
        ForeignKey(
            entity = CompetitorEntity::class,
            parentColumns = ["id"],
            childColumns = ["competitorId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = StageEntity::class,
            parentColumns = ["id"],
            childColumns = ["stageId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("competitorId"), Index("stageId")]
)
data class ScoreEntity(
    @PrimaryKey val id: String,
    val competitorId: String,
    val stageId: String,
    /** JSON-encoded Map<targetId, score> e.g. {"t1":5,"t2":3} */
    val targetScoresJson: String,
    /** JSON-encoded List<penaltyName> e.g. ["NoShoot","NoShoot"] */
    val penaltiesJson: String = "[]"
)