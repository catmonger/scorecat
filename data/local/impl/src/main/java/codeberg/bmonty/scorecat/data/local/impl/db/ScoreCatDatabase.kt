package codeberg.bmonty.scorecat.data.local.impl.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import codeberg.bmonty.scorecat.data.local.api.db.StageEntity
import codeberg.bmonty.scorecat.data.local.api.db.TargetEntity
import codeberg.bmonty.scorecat.data.local.api.db.CompetitorEntity
import codeberg.bmonty.scorecat.data.local.api.db.ScoreEntity

@Database(
    entities = [
        StageEntity::class,
        TargetEntity::class,
        CompetitorEntity::class,
        ScoreEntity::class
    ],
    version = 2,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class ScoreCatDatabase : RoomDatabase() {
    abstract fun stageDao(): StageDaoImpl
    abstract fun competitorDao(): CompetitorDaoImpl
    abstract fun scoreDao(): ScoreDaoImpl
}
