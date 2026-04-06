package codeberg.bmonty.scorecat.data.api

data class Score(
    val id: String,
    val competitor: Competitor,
    val stage: Stage,
    /** Maps target ID → per-zone hit breakdown for that target. */
    val targetScores: Map<String, TargetScore>,
    val penalties: List<Penalty> = emptyList()
)
