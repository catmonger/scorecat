package codeberg.bmonty.scorecat.data.local.api.db

import codeberg.bmonty.scorecat.data.api.Competitor
import codeberg.bmonty.scorecat.data.api.Penalty
import codeberg.bmonty.scorecat.data.api.Score
import codeberg.bmonty.scorecat.data.api.Stage
import codeberg.bmonty.scorecat.data.api.Target
import codeberg.bmonty.scorecat.data.api.TargetScore
import codeberg.bmonty.scorecat.data.api.UspsaHitZone
import codeberg.bmonty.scorecat.data.api.PcslHitZone

/**
 * Extension functions for converting between Room entities and domain models.
 */

fun ScoreEntity.toDomain(
    competitors: Map<String, CompetitorEntity>,
    stages: Map<String, StageEntity>
): Score {
    val competitor = competitors[competitorId]?.toDomain()
        ?: throw IllegalStateException("Competitor not found: $competitorId")
    val stage = stages[stageId]?.toDomain()
        ?: throw IllegalStateException("Stage not found: $stageId")

    return Score(
        id = id,
        competitor = competitor,
        stage = stage,
        targetScores = parseTargetScores(targetScoresJson),
        penalties = parsePenalties(penaltiesJson)
    )
}

fun ScoreWithDetails.toDomain(): Score {
    val competitor = competitorEntity.toDomain()
    val stage = stageEntity.toDomain()

    return Score(
        id = scoreEntity.id,
        competitor = competitor,
        stage = stage,
        targetScores = parseTargetScores(scoreEntity.targetScoresJson),
        penalties = parsePenalties(scoreEntity.penaltiesJson)
    )
}

fun CompetitorEntity.toDomain(): Competitor = Competitor(
    id = id,
    name = name,
    power = codeberg.bmonty.scorecat.data.api.Power.valueOf(power),
    competitorClass = competitorClass
)

fun StageEntity.toDomain(): Stage = Stage(
    id = id,
    type = codeberg.bmonty.scorecat.data.api.StageType.valueOf(type),
    targets = emptyList(),
    name = name
)

fun TargetEntity.toDomain(): Target = Target(
    id = id,
    type = codeberg.bmonty.scorecat.data.api.TargetType.valueOf(type),
    requiredHits = requiredHits.toShort()
)

fun StageWithTargets.toDomain(): Stage = stage.toDomain().copy(targets = targets.map { it.toDomain() })

fun Target.toEntity(stageId: String): TargetEntity = TargetEntity(
    id = id,
    stageId = stageId,
    type = type.name,
    requiredHits = requiredHits.toInt()
)

fun Stage.toEntity(): StageEntity = StageEntity(
    id = id,
    type = type.name,
    name = name,
    numberOfTargets = targets.size
)

fun Score.toEntity(): ScoreEntity = ScoreEntity(
    id = id,
    competitorId = competitor.id,
    stageId = stage.id,
    targetScoresJson = serializeTargetScores(targetScores),
    penaltiesJson = serializePenalties(penalties)
)

// ── TargetScore serialization ─────────────────────────────────────────────

private fun serializeTargetScores(scores: Map<String, TargetScore>): String {
    val parts = mutableListOf<String>()
    scores.forEach { (targetId, targetScore) ->
        val targetPart = StringBuilder().apply {
            append(targetId)
            append(":")
            when (targetScore) {
                is TargetScore.USPSA -> {
                    append("USPSA:")
                    val hits = targetScore.hits.entries.joinToString(",") { (zone, count) ->
                        "${uspsaZoneToKey(zone)}$count"
                    }
                    append(hits)
                }
                is TargetScore.PCSL -> {
                    append("PCSL:")
                    val hits = targetScore.hits.entries.joinToString(",") { (zone, count) ->
                        "${pcslZoneToKey(zone)}$count"
                    }
                    append(hits)
                }
            }
        }
        parts.add(targetPart.toString())
    }
    return parts.joinToString("|")
}

private fun parseTargetScores(json: String): Map<String, TargetScore> {
    val result = mutableMapOf<String, TargetScore>()
    if (json.isBlank()) return result
    
    json.split("|").forEach { targetPart ->
        val parts = targetPart.split(":", limit = 2)
        if (parts.size < 2) return@forEach
        
        val targetId = parts[0]
        val typeAndHits = parts[1]
        
        val hitParts = typeAndHits.split(":", limit = 2)
        if (hitParts.size < 2) return@forEach
        
        val zoneData = hitParts[1]
        result[targetId] = when (hitParts[0]) {
            "USPSA" -> {
                val hits = mutableMapOf<UspsaHitZone, Int>()
                zoneData.split(",").forEach { hit ->
                    if (hit.isEmpty()) return@forEach
                    val zoneChar = hit.first()
                    val count = hit.substring(1).toIntOrNull() ?: 0
                    hits[keyToUspsaZone(zoneChar.toString())] = count
                }
                TargetScore.USPSA(hits)
            }
            "PCSL" -> {
                val hits = mutableMapOf<PcslHitZone, Int>()
                zoneData.split(",").forEach { hit ->
                    if (hit.isEmpty()) return@forEach
                    val zoneChar = hit.first()
                    val count = hit.substring(1).toIntOrNull() ?: 0
                    hits[keyToPcslZone(zoneChar.toString())] = count
                }
                TargetScore.PCSL(hits)
            }
            else -> throw IllegalArgumentException("Unknown target score type in: $targetPart")
        }
    }
    return result
}

// ── Zone key helpers ──────────────────────────────────────────────────────

private fun uspsaZoneToKey(zone: UspsaHitZone): String = when (zone) {
    is UspsaHitZone.A  -> "A"
    is UspsaHitZone.C  -> "C"
    is UspsaHitZone.D  -> "D"
    is UspsaHitZone.M  -> "M"
    is UspsaHitZone.NS -> "NS"
}

private fun keyToUspsaZone(key: String): UspsaHitZone = when (key) {
    "A"  -> UspsaHitZone.A
    "C"  -> UspsaHitZone.C
    "D"  -> UspsaHitZone.D
    "M"  -> UspsaHitZone.M
    "NS" -> UspsaHitZone.NS
    else -> throw IllegalArgumentException("Unknown USPSA zone key: $key")
}

private fun pcslZoneToKey(zone: PcslHitZone): String = when (zone) {
    is PcslHitZone.K  -> "K"
    is PcslHitZone.A  -> "A"
    is PcslHitZone.C  -> "C"
    is PcslHitZone.D  -> "D"
    is PcslHitZone.M  -> "M"
    is PcslHitZone.NS -> "NS"
}

private fun keyToPcslZone(key: String): PcslHitZone = when (key) {
    "K"  -> PcslHitZone.K
    "A"  -> PcslHitZone.A
    "C"  -> PcslHitZone.C
    "D"  -> PcslHitZone.D
    "M"  -> PcslHitZone.M
    "NS" -> PcslHitZone.NS
    else -> throw IllegalArgumentException("Unknown PCSL zone key: $key")
}

// ── Penalty serialization ─────────────────────────────────────────────────

private fun serializePenalties(penalties: List<Penalty>): String {
    return penalties.joinToString("|") { penaltyToKey(it) }
}

private fun parsePenalties(json: String): List<Penalty> {
    if (json.isBlank()) return emptyList()
    return json.split("|").map { keyToPenalty(it) }
}

private fun penaltyToKey(penalty: Penalty): String = when (penalty) {
    is Penalty.NoShoot -> "NoShoot"
    else -> throw IllegalArgumentException("Unknown penalty: $penalty")
}

private fun keyToPenalty(key: String): Penalty = when (key) {
    "NoShoot" -> Penalty.NoShoot
    else -> throw IllegalArgumentException("Unknown penalty key: $key")
}