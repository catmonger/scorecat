package codeberg.bmonty.scorecat.data.api

data class Target(
    val id: String,
    val type: TargetType,
    val requiredHits: Short
)
