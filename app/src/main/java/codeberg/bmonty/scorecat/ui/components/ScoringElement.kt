package codeberg.bmonty.scorecat.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import codeberg.bmonty.scorecat.data.api.PcslHitZone
import codeberg.bmonty.scorecat.data.api.Target
import codeberg.bmonty.scorecat.data.api.TargetScore
import codeberg.bmonty.scorecat.data.api.TargetType
import codeberg.bmonty.scorecat.data.api.UspsaHitZone

/**
 * Displays a row of scoring zone buttons for [target] given the current [targetScore].
 *
 * Each button shows the zone label when no hits are recorded, or the hit count when > 0.
 * Scoring zones (A/C/D for USPSA; K/A/C/D for PCSL) turn green when hits are recorded and
 * the total scoring hits do not exceed [Target.requiredHits]; they turn red when over the limit.
 * Miss (M) and No-Shoot (NS) always turn red when hits > 0.
 *
 * @param onHitZoneTap called with the zone label string when a button is tapped.
 */
@Composable
fun ScoringElement(
    target: Target,
    targetScore: TargetScore,
    onHitZoneTap: (String) -> Unit = {}
) {
    data class ZoneEntry(val label: String, val hits: Int, val isPenaltyZone: Boolean)

    data class ScoringState(val entries: List<ZoneEntry>, val totalScoringHits: Int)

    val state: ScoringState = when (targetScore) {
        is TargetScore.USPSA -> {
            val entries = listOf(
                UspsaHitZone.A,
                UspsaHitZone.C,
                UspsaHitZone.D,
                UspsaHitZone.M,
                UspsaHitZone.NS,
            ).map { zone ->
                ZoneEntry(
                    label = zone.label(),
                    hits = targetScore.hits[zone] ?: 0,
                    isPenaltyZone = zone is UspsaHitZone.M || zone is UspsaHitZone.NS
                )
            }
            val total = (targetScore.hits[UspsaHitZone.A] ?: 0) +
                        (targetScore.hits[UspsaHitZone.C] ?: 0) +
                        (targetScore.hits[UspsaHitZone.D] ?: 0)
            ScoringState(entries, total)
        }
        is TargetScore.PCSL -> {
            val entries = listOf(
                PcslHitZone.K,
                PcslHitZone.A,
                PcslHitZone.C,
                PcslHitZone.D,
                PcslHitZone.M,
                PcslHitZone.NS,
            ).map { zone ->
                ZoneEntry(
                    label = zone.label(),
                    hits = targetScore.hits[zone] ?: 0,
                    isPenaltyZone = zone is PcslHitZone.M || zone is PcslHitZone.NS
                )
            }
            // K counts as 2 hits toward the required-hits limit
            val total = (targetScore.hits[PcslHitZone.K] ?: 0) * 2 +
                        (targetScore.hits[PcslHitZone.A] ?: 0) +
                        (targetScore.hits[PcslHitZone.C] ?: 0) +
                        (targetScore.hits[PcslHitZone.D] ?: 0)
            ScoringState(entries, total)
        }
    }

    val entries = state.entries
    val overLimit = state.totalScoringHits > target.requiredHits

    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        entries.forEach { entry ->
            val color = when {
                entry.hits == 0 -> Color.White
                entry.isPenaltyZone -> Color.Red
                overLimit -> Color.Red
                else -> Color.Green
            }
            ScoringSquare(
                label = entry.label,
                hits = entry.hits,
                color = color,
                onClick = { onHitZoneTap(entry.label) }
            )
        }
    }
}

@Composable
private fun ScoringSquare(
    label: String,
    hits: Int,
    color: Color,
    onClick: () -> Unit
) {
    Box(
        Modifier
            .scoreButton(color)
            .clickable(onClick = onClick)
    ) {
        Text(
            modifier = Modifier.align(Alignment.Center),
            text = if (hits > 0) hits.toString() else label
        )
    }
}

private fun UspsaHitZone.label(): String = when (this) {
    UspsaHitZone.A  -> "A"
    UspsaHitZone.C  -> "C"
    UspsaHitZone.D  -> "D"
    UspsaHitZone.M  -> "M"
    UspsaHitZone.NS -> "NS"
}

private fun PcslHitZone.label(): String = when (this) {
    PcslHitZone.K  -> "K"
    PcslHitZone.A  -> "A"
    PcslHitZone.C  -> "C"
    PcslHitZone.D  -> "D"
    PcslHitZone.M  -> "M"
    PcslHitZone.NS -> "NS"
}

@Preview
@Composable
private fun PreviewUspsaValid() {
    ScoringElement(
        target = Target("1", TargetType.PAPER, 6),
        targetScore = TargetScore.USPSA(
            hits = mapOf(
                UspsaHitZone.A to 4,
                UspsaHitZone.C to 2,
            )
        )
    )
}

@Preview
@Composable
private fun PreviewUspsaOverLimit() {
    ScoringElement(
        target = Target("1", TargetType.PAPER, 6),
        targetScore = TargetScore.USPSA(
            hits = mapOf(
                UspsaHitZone.A to 5,
                UspsaHitZone.C to 3,
            )
        )
    )
}

@Preview
@Composable
private fun PreviewUspsaPenalty() {
    ScoringElement(
        target = Target("1", TargetType.PAPER, 6),
        targetScore = TargetScore.USPSA(
            hits = mapOf(
                UspsaHitZone.A to 4,
                UspsaHitZone.M to 1,
                UspsaHitZone.NS to 2,
            )
        )
    )
}

// 1 K (=2 hits) + 2 A (=2 hits) = 4 total — exactly at limit, green
@Preview
@Composable
private fun PreviewPcslValid() {
    ScoringElement(
        target = Target("2", TargetType.PAPER, 4),
        targetScore = TargetScore.PCSL(
            hits = mapOf(
                PcslHitZone.K to 1,
                PcslHitZone.A to 2,
            )
        )
    )
}

// 1 K (=2 hits) + 3 A (=3 hits) = 5 total — over limit, red
@Preview
@Composable
private fun PreviewPcslOverLimit() {
    ScoringElement(
        target = Target("2", TargetType.PAPER, 4),
        targetScore = TargetScore.PCSL(
            hits = mapOf(
                PcslHitZone.K to 1,
                PcslHitZone.A to 3,
            )
        )
    )
}
