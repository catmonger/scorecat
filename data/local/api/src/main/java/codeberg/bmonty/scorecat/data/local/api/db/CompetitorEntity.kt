package codeberg.bmonty.scorecat.data.local.api.db

import androidx.room.Entity
import androidx.room.PrimaryKey
import codeberg.bmonty.scorecat.data.api.Power

@Entity(tableName = "competitors")
data class CompetitorEntity(
    @PrimaryKey val id: String,
    val name: String,
    val power: Power,
    val competitorClass: String
)