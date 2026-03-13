package codeberg.bmonty.scorecat.data.local.impl

import codeberg.bmonty.scorecat.data.api.Stage
import codeberg.bmonty.scorecat.data.api.StageType
import codeberg.bmonty.scorecat.data.api.Target
import codeberg.bmonty.scorecat.data.local.api.StageLocalSource
import codeberg.bmonty.scorecat.data.local.impl.db.StageDaoImpl
import codeberg.bmonty.scorecat.data.local.api.db.StageEntity
import codeberg.bmonty.scorecat.data.local.api.db.TargetEntity
import javax.inject.Inject

class StageLocalSourceImpl @Inject constructor(
    private val stageDao: StageDaoImpl
) : StageLocalSource {

    override suspend fun getStages(): List<Stage> {
        val stages = stageDao.getAllStages()
        return stages.map { stage ->
            val targets = stageDao.getTargetsForStage(stage.id)
            Stage(
                id = stage.id,
                type = stage.type,
                name = stage.name,
                targets = targets.map { it.toDomain() }
            )
        }
    }

    override suspend fun addStage(stage: Stage) {
        val stageWithGeneratedName = generateStageName(stage)
        val stageEntity = stageWithGeneratedName.toEntity()
        stageDao.insertStage(stageEntity)
        val targetEntities = stageWithGeneratedName.targets.map { it.toEntity(stageWithGeneratedName.id) }
        stageDao.insertTargets(targetEntities)
    }

    override suspend fun modifyStage(stage: Stage) {
        stageDao.deleteStage(stage.id)
        val stageWithGeneratedName = generateStageName(stage)
        val stageEntity = stageWithGeneratedName.toEntity()
        stageDao.insertStage(stageEntity)
        val targetEntities = stageWithGeneratedName.targets.map { it.toEntity(stageWithGeneratedName.id) }
        stageDao.insertTargets(targetEntities)
    }

    private fun TargetEntity.toDomain(): Target = Target(
        id = id,
        type = type,
        requiredHits = requiredHits
    )

    private fun Stage.toEntity(): StageEntity = StageEntity(
        id = id,
        type = type,
        name = name
    )

    private fun Target.toEntity(stageId: String): TargetEntity = TargetEntity(
        id = id,
        stageId = stageId,
        type = type,
        requiredHits = requiredHits
    )

    private suspend fun generateStageName(stage: Stage): Stage {
        val existingNames = stageDao.getStageNamesByType(stage.type)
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