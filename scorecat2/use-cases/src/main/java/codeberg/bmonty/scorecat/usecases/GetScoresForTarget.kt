package codeberg.bmonty.scorecat.usecases

import codeberg.bmonty.scorecat.data.api.ScoreRepository
import codeberg.bmonty.scorecat.data.api.StageRepository
import codeberg.bmonty.scorecat.data.api.Target
import codeberg.bmonty.scorecat.data.api.TargetScore
import javax.inject.Inject

/**
 * Returns the [TargetScore] (if any) recorded for each [Target] on a given stage,
 * for a specific [Competitor].
 *
 * The result is a list of [TargetScoreResult], one entry per target on the stage,
 * preserving the stage's target order. [TargetScoreResult.score] is null when no
 * score has been recorded for that target yet.
 */
class GetScoresForTarget @Inject constructor(
    private val stageRepository: StageRepository,
    private val scoreRepository: ScoreRepository
) {
    data class TargetScoreResult(
        val target: Target,
        val score: TargetScore?
    )

    suspend operator fun invoke(
        stageId: String,
        competitorId: String
    ): List<TargetScoreResult> {
        val stage = stageRepository.getStages().firstOrNull { it.id == stageId }
            ?: return emptyList()

        // Find the score record for this competitor on this stage (at most one).
        val scoreRecord = scoreRepository
            .getScoresForStage(stageId)
            .firstOrNull { it.competitor.id == competitorId }

        return stage.targets.map { target ->
            TargetScoreResult(
                target = target,
                score = scoreRecord?.targetScores?.get(target.id)
                    ?: TargetScore.getEmptyScore(stage.type)
            )
        }
    }
}
