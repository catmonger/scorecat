package codeberg.bmonty.scorecat.usecases

import codeberg.bmonty.scorecat.data.api.Stage
import codeberg.bmonty.scorecat.data.api.StageRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GetStagesUseCase @Inject constructor(
    private val stageRepository: StageRepository
) {
    operator fun invoke(): Flow<List<Stage>> {
        return flow {
            emit(stageRepository.getStages())
        }
    }
}