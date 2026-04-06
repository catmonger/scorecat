package codeberg.bmonty.scorecat.data.api

/**
 * Hit zones for a USPSA paper target.
 *
 * [pointsMinor] and [pointsMajor] are null for NS because it is tracked as a [Penalty],
 * not a scoring zone.
 */
sealed class UspsaHitZone(val pointsMinor: Int?, val pointsMajor: Int?) {
    object A  : UspsaHitZone(pointsMinor = 5, pointsMajor = 5)
    object C  : UspsaHitZone(pointsMinor = 3, pointsMajor = 4)
    object D  : UspsaHitZone(pointsMinor = 1, pointsMajor = 2)
    object M  : UspsaHitZone(pointsMinor = 0, pointsMajor = 0)
    /** No-Shoot — tracked for hit count; scoring handled via [Penalty.NoShoot]. */
    object NS : UspsaHitZone(pointsMinor = null, pointsMajor = null)
}
