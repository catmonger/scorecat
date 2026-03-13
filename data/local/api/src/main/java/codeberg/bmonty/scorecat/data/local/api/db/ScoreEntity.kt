package codeberg.bmonty.scorecat.data.local.api.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "scores")
data class ScoreEntity(
    @PrimaryKey val id: String,
    val competitorId: String,
    val stageId: String,
    val targetScoresJson: String,
    val penaltiesJson: String
)