package codeberg.bmonty.scorecat.data.local.api.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "competitors")
data class CompetitorEntity(
    @PrimaryKey val id: String,
    val name: String,
    val power: String,
    val competitorClass: String
)