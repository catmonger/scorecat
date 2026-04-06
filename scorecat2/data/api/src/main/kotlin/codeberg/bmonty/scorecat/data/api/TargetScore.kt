package codeberg.bmonty.scorecat.data.api

/**
 * Per-target hit breakdown, keyed by zone.
 * The map value is the number of hits in that zone.
 */
sealed class TargetScore {
    data class USPSA(val hits: Map<UspsaHitZone, Int> = emptyMap()) : TargetScore()

    data class PCSL(val hits: Map<PcslHitZone, Int> = emptyMap()) : TargetScore()

    companion object {
        fun getEmptyScore(type: StageType): TargetScore {
            return when (type) {
                StageType.USPSA -> USPSA()
                StageType.PCSL -> PCSL()
            }
        }
    }
}
