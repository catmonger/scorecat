package codeberg.bmonty.scorecat.data.local.api.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "stages")
data class StageEntity(
    @PrimaryKey val id: String,
    val type: String,
    val name: String,
    val numberOfTargets: Int
)