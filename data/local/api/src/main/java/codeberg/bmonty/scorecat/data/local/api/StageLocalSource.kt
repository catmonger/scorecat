package codeberg.bmonty.scorecat.data.local.api

import codeberg.bmonty.scorecat.data.api.Stage

interface StageLocalSource {
    suspend fun getStages(): List<Stage>
    suspend fun addStage(stage: Stage)
    suspend fun modifyStage(stage: Stage)
}
