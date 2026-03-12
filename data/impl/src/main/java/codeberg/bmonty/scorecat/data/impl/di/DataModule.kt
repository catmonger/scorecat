package codeberg.bmonty.scorecat.data.impl.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import codeberg.bmonty.scorecat.data.api.CompetitorRepository
import codeberg.bmonty.scorecat.data.api.ScoreRepository
import codeberg.bmonty.scorecat.data.api.StageRepository
import codeberg.bmonty.scorecat.data.impl.CompetitorRepositoryImpl
import codeberg.bmonty.scorecat.data.impl.ScoreRepositoryImpl
import codeberg.bmonty.scorecat.data.impl.StageRepositoryImpl
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {

    @Binds
    @Singleton
    abstract fun bindStageRepository(
        impl: StageRepositoryImpl
    ): StageRepository

    @Binds
    @Singleton
    abstract fun bindCompetitorRepository(
        impl: CompetitorRepositoryImpl
    ): CompetitorRepository

    @Binds
    @Singleton
    abstract fun bindScoreRepository(
        impl: ScoreRepositoryImpl
    ): ScoreRepository
}
