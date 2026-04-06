package codeberg.bmonty.scorecat.data.api

/**
 * Hit zones for a PCSL paper target.
 *
 * PCSL is power-factor-neutral; a single [points] value applies regardless of power.
 * [points] is null for NS because it is tracked as a [Penalty], not a scoring zone.
 */
sealed class PcslHitZone(val points: Int?) {
    object K  : PcslHitZone(points = 10)
    object A  : PcslHitZone(points = 5)
    object C  : PcslHitZone(points = 3)
    object D  : PcslHitZone(points = 1)
    object M  : PcslHitZone(points = 0)
    /** No-Shoot — tracked for hit count; scoring handled via [Penalty.NoShoot]. */
    object NS : PcslHitZone(points = null)
}
