package codeberg.bmonty.scorecat.data.api

sealed class Penalty(val name: String, val score: Int) {
    object NoShoot : Penalty(name = "No Shoot", score = -10)
}
