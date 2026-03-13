package codeberg.bmonty.scorecat.data.local.impl.di

import android.content.Context
import androidx.room.Room
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import codeberg.bmonty.scorecat.data.local.api.CompetitorLocalSource
import codeberg.bmonty.scorecat.data.local.api.ScoreLocalSource
import codeberg.bmonty.scorecat.data.local.api.StageLocalSource
import codeberg.bmonty.scorecat.data.local.impl.CompetitorLocalSourceImpl
import codeberg.bmonty.scorecat.data.local.impl.ScoreLocalSourceImpl
import codeberg.bmonty.scorecat.data.local.impl.StageLocalSourceImpl
import codeberg.bmonty.scorecat.data.local.impl.db.CompetitorDaoImpl
import codeberg.bmonty.scorecat.data.local.impl.db.ScoreDaoImpl
import codeberg.bmonty.scorecat.data.local.impl.db.StageDaoImpl
import codeberg.bmonty.scorecat.data.local.impl.db.ScoreCatDatabase
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class LocalModule {

    @Binds
    @Singleton
    abstract fun bindStageLocalSource(
        impl: StageLocalSourceImpl
    ): StageLocalSource

    @Binds
    @Singleton
    abstract fun bindCompetitorLocalSource(
        impl: CompetitorLocalSourceImpl
    ): CompetitorLocalSource

    @Binds
    @Singleton
    abstract fun bindScoreLocalSource(
        impl: ScoreLocalSourceImpl
    ): ScoreLocalSource

    companion object {

        @Provides
        @Singleton
        fun provideScoreCatDatabase(
            @ApplicationContext context: Context
        ): ScoreCatDatabase = Room.databaseBuilder(
            context,
            ScoreCatDatabase::class.java,
            "scorecat.db"
        ).fallbackToDestructiveMigration(true).build()

        @Provides
        @Singleton
        fun provideStageDao(db: ScoreCatDatabase): StageDaoImpl = db.stageDao()

        @Provides
        @Singleton
        fun provideCompetitorDao(db: ScoreCatDatabase): CompetitorDaoImpl = db.competitorDao()

        @Provides
        @Singleton
        fun provideScoreDao(db: ScoreCatDatabase): ScoreDaoImpl = db.scoreDao()
    }
}