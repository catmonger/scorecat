package codeberg.bmonty.scorecat.usecases

import codeberg.bmonty.scorecat.data.api.Stage
import codeberg.bmonty.scorecat.data.api.StageRepository
import javax.inject.Inject

class GetStagesUseCase @Inject constructor(
    private val stageRepository: StageRepository
) {
    suspend operator fun invoke(): List<Stage> {
        return stageRepository.getStages()
    }
}
