package codeberg.bmonty.scorecat.data.api

data class Stage(
    val id: String,
    val type: StageType,
    val targets: List<Target>,
    val name: String
)
