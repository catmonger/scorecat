package codeberg.bmonty.scorecat.data.local.api.db

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "targets",
    foreignKeys = [ForeignKey(
        entity = StageEntity::class,
        parentColumns = ["id"],
        childColumns = ["stageId"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("stageId")]
)
data class TargetEntity(
    @PrimaryKey val id: String,
    val stageId: String,
    val type: String,
    val requiredHits: Int
)