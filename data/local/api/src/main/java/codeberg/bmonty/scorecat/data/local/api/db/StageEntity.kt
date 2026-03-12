package codeberg.bmonty.scorecat.data.local.api.db

import androidx.room.Entity
import androidx.room.PrimaryKey
import codeberg.bmonty.scorecat.data.api.StageType

@Entity(tableName = "stages")
data class StageEntity(
    @PrimaryKey val id: String,
    val type: StageType,
    val name: String = ""
)