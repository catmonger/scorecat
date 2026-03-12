package codeberg.bmonty.scorecat.data.api

data class Competitor(
    val id: String,
    val name: String,
    val power: Power,
    val competitorClass: String
)
