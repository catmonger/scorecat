package codeberg.bmonty.scorecat.data.impl

import codeberg.bmonty.scorecat.data.api.Stage
import codeberg.bmonty.scorecat.data.api.StageRepository
import codeberg.bmonty.scorecat.data.local.api.StageLocalSource
import javax.inject.Inject

class StageRepositoryImpl @Inject constructor(
    private val localSource: StageLocalSource
) : StageRepository {
    override suspend fun getStages(): List<Stage> {
        return localSource.getStages()
    }

    override suspend fun addStage(stage: Stage) {
        localSource.addStage(stage)
    }

    override suspend fun modifyStage(stage: Stage) {
        localSource.modifyStage(stage)
    }
}
