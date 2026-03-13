package codeberg.bmonty.scorecat.data.local.impl

import codeberg.bmonty.scorecat.data.api.Stage
import codeberg.bmonty.scorecat.data.api.StageType
import codeberg.bmonty.scorecat.data.api.Target
import codeberg.bmonty.scorecat.data.local.api.StageLocalSource
import codeberg.bmonty.scorecat.data.local.api.db.StageDaoApi
import codeberg.bmonty.scorecat.data.local.api.db.StageEntity
import codeberg.bmonty.scorecat.data.local.api.db.StageWithTargets
import codeberg.bmonty.scorecat.data.local.api.db.TargetEntity
import codeberg.bmonty.scorecat.data.local.api.db.toDomain
import codeberg.bmonty.scorecat.data.local.api.db.toEntity
import javax.inject.Inject

class StageLocalSourceImpl @Inject constructor(
    private val stageDao: StageDaoApi
) : StageLocalSource {

    override suspend fun getStages(): List<Stage> {
        return stageDao.getAllStagesWithTargets().map { it.toDomain() }
    }

    override suspend fun addStage(stage: Stage) {
        val stageWithGeneratedName = generateStageName(stage)
        stageDao.insertStage(stageWithGeneratedName.toEntity())
        stageDao.insertTargets(stageWithGeneratedName.targets.map { it.toEntity(stageWithGeneratedName.id) })
    }

    override suspend fun modifyStage(stage: Stage) {
        stageDao.deleteStage(stage.id)
        val stageWithGeneratedName = generateStageName(stage)
        stageDao.insertStage(stageWithGeneratedName.toEntity())
        stageDao.insertTargets(stageWithGeneratedName.targets.map { it.toEntity(stageWithGeneratedName.id) })
    }

    private suspend fun generateStageName(stage: Stage): Stage {
        val existingNames = stageDao.getStageNamesByType(stage.type.name)
        val baseName = getBaseNameForType(stage.type)
        
        return if (stage.name.isBlank()) {
            val generatedName = findOrCreateName(baseName, existingNames)
            stage.copy(name = generatedName)
        } else {
            stage
        }
    }

    private fun getBaseNameForType(stageType: StageType): String =
        when (stageType) {
            StageType.USPSA -> "USPSA Stage"
            StageType.PCSL -> "PCSL Stage"
        }

    private fun findOrCreateName(baseName: String, existingNames: List<String>): String {
        var number = 1
        var candidateName = "$baseName $number"
        
        while (existingNames.contains(candidateName)) {
            number++
            candidateName = "$baseName $number"
        }
        
        return candidateName
    }
}