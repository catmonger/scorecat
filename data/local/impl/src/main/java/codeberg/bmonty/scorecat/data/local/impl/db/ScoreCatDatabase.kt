package codeberg.bmonty.scorecat.data.local.impl.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import codeberg.bmonty.scorecat.data.local.api.db.StageEntity
import codeberg.bmonty.scorecat.data.local.api.db.TargetEntity
import codeberg.bmonty.scorecat.data.local.api.db.CompetitorEntity
import codeberg.bmonty.scorecat.data.local.api.db.ScoreEntity

/**
 * Room database for ScoreCat.
 *
 * Note: This database does NOT define DAOs via @Database because we're using
 * standalone @Dao implementations in :data:local:impl instead of Room's generated DAOs.
 * The DAO methods are implemented directly in StageDaoImpl, CompetitorDaoImpl, and ScoreDaoImpl.
 */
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
    // These methods are kept for potential future use with Room-generated DAOs
    // Currently, we use standalone @Dao implementations instead
    abstract fun stageDao(): StageDaoImpl
    abstract fun competitorDao(): CompetitorDaoImpl
    abstract fun scoreDao(): ScoreDaoImpl
}