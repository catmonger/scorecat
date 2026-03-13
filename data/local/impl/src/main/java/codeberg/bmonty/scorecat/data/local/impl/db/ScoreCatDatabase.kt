package codeberg.bmonty.scorecat.data.local.impl.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import codeberg.bmonty.scorecat.data.local.api.db.StageEntity
import codeberg.bmonty.scorecat.data.local.api.db.TargetEntity
import codeberg.bmonty.scorecat.data.local.api.db.CompetitorEntity
import codeberg.bmonty.scorecat.data.local.api.db.ScoreEntity
import codeberg.bmonty.scorecat.data.local.api.db.ScoreWithDetails
import codeberg.bmonty.scorecat.data.local.api.db.StageWithTargets

@Database(
    entities = [
        StageEntity::class,
        TargetEntity::class,
        CompetitorEntity::class,
        ScoreEntity::class,
        ScoreWithDetails::class,
        StageWithTargets::class
    ],
    version = 3,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class ScoreCatDatabase : RoomDatabase() {
    // These methods return the Room-generated DAO implementations
    abstract fun stageDao(): codeberg.bmonty.scorecat.data.local.api.db.StageDaoApi
    abstract fun competitorDao(): codeberg.bmonty.scorecat.data.local.api.db.CompetitorDaoApi
    abstract fun scoreDao(): codeberg.bmonty.scorecat.data.local.api.db.ScoreDaoApi
}
