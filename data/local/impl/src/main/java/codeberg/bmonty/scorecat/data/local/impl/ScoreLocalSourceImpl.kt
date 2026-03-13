package codeberg.bmonty.scorecat.data.local.impl

import codeberg.bmonty.scorecat.data.api.Competitor
import codeberg.bmonty.scorecat.data.api.PcslHitZone
import codeberg.bmonty.scorecat.data.api.Penalty
import codeberg.bmonty.scorecat.data.api.Score
import codeberg.bmonty.scorecat.data.api.Stage
import codeberg.bmonty.scorecat.data.api.Target
import codeberg.bmonty.scorecat.data.api.TargetScore
import codeberg.bmonty.scorecat.data.api.UspsaHitZone
import codeberg.bmonty.scorecat.data.local.api.ScoreLocalSource
import codeberg.bmonty.scorecat.data.local.api.db.CompetitorEntity
import codeberg.bmonty.scorecat.data.local.api.db.ScoreEntity
import codeberg.bmonty.scorecat.data.local.api.db.StageEntity
import codeberg.bmonty.scorecat.data.local.api.db.TargetEntity
import codeberg.bmonty.scorecat.data.local.impl.db.CompetitorDaoImpl
import codeberg.bmonty.scorecat.data.local.impl.db.ScoreDaoImpl
import codeberg.bmonty.scorecat.data.local.impl.db.StageDaoImpl
import org.json.JSONArray
import org.json.JSONObject
import javax.inject.Inject

class ScoreLocalSourceImpl @Inject constructor(
    private val scoreDao: ScoreDaoImpl,
    private val competitorDao: CompetitorDaoImpl,
    private val stageDao: StageDaoImpl
) : ScoreLocalSource {

    override suspend fun getScores(): List<Score> =
        scoreDao.getAllScores().map { it.toDomain() }

    override suspend fun getScoresForCompetitor(competitorId: String): List<Score> =
        scoreDao.getScoresForCompetitor(competitorId).map { it.toDomain() }

    override suspend fun getScoresForStage(stageId: String): List<Score> =
        scoreDao.getScoresForStage(stageId).map { it.toDomain() }

    override suspend fun addScore(score: Score) {
        scoreDao.insertScore(score.toEntity())
    }

    override suspend fun modifyScore(score: Score) {
        scoreDao.insertScore(score.toEntity())
    }

    override suspend fun deleteScore(id: String) {
        scoreDao.deleteScore(id)
    }

    // ── Domain mapping ────────────────────────────────────────────────────────

    private suspend fun ScoreEntity.toDomain(): Score {
        val competitor = competitorDao.getAllCompetitors().first { it.id == competitorId }
        val stage = stageDao.getAllStages().first { it.id == stageId }
        val targets = stageDao.getTargetsForStage(stageId)

        return Score(
            id = id,
            competitor = competitor.toDomain(),
            stage = stage.toDomain(targets),
            targetScores = parseTargetScores(targetScoresJson),
            penalties = parsePenalties(penaltiesJson)
        )
    }

    private fun CompetitorEntity.toDomain(): Competitor = Competitor(
        id = id,
        name = name,
        power = power,
        competitorClass = competitorClass
    )

    private fun StageEntity.toDomain(targets: List<TargetEntity>): Stage = Stage(
        id = id,
        type = type,
        targets = targets.map { it.toDomain() },
        name = name
    )

    private fun TargetEntity.toDomain(): Target = Target(
        id = id,
        type = type,
        requiredHits = requiredHits
    )

    private fun Score.toEntity(): ScoreEntity = ScoreEntity(
        id = id,
        competitorId = competitor.id,
        stageId = stage.id,
        targetScoresJson = serializeTargetScores(targetScores),
        penaltiesJson = serializePenalties(penalties)
    )

    // ── TargetScore serialization ─────────────────────────────────────────────

    private fun serializeTargetScores(scores: Map<String, TargetScore>): String {
        val root = JSONObject()
        scores.forEach { (targetId, targetScore) ->
            val entry = JSONObject()
            when (targetScore) {
                is TargetScore.USPSA -> {
                    entry.put("type", "USPSA")
                    val hits = JSONObject()
                    targetScore.hits.forEach { (zone, count) ->
                        hits.put(uspsaZoneToKey(zone), count)
                    }
                    entry.put("hits", hits)
                }
                is TargetScore.PCSL -> {
                    entry.put("type", "PCSL")
                    val hits = JSONObject()
                    targetScore.hits.forEach { (zone, count) ->
                        hits.put(pcslZoneToKey(zone), count)
                    }
                    entry.put("hits", hits)
                }
            }
            root.put(targetId, entry)
        }
        return root.toString()
    }

    private fun parseTargetScores(json: String): Map<String, TargetScore> {
        val result = mutableMapOf<String, TargetScore>()
        val root = JSONObject(json)
        root.keys().forEach { targetId ->
            val entry = root.getJSONObject(targetId)
            val hitsJson = entry.getJSONObject("hits")
            result[targetId] = when (entry.getString("type")) {
                "USPSA" -> {
                    val hits = mutableMapOf<UspsaHitZone, Int>()
                    hitsJson.keys().forEach { key ->
                        hits[keyToUspsaZone(key)] = hitsJson.getInt(key)
                    }
                    TargetScore.USPSA(hits)
                }
                "PCSL" -> {
                    val hits = mutableMapOf<PcslHitZone, Int>()
                    hitsJson.keys().forEach { key ->
                        hits[keyToPcslZone(key)] = hitsJson.getInt(key)
                    }
                    TargetScore.PCSL(hits)
                }
                else -> throw IllegalArgumentException("Unknown target score type in: $entry")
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
        val array = JSONArray()
        penalties.forEach { array.put(penaltyToKey(it)) }
        return array.toString()
    }

    private fun parsePenalties(json: String): List<Penalty> {
        val array = JSONArray(json)
        return (0 until array.length()).map { keyToPenalty(array.getString(it)) }
    }

    private fun penaltyToKey(penalty: Penalty): String = when (penalty) {
        is Penalty.NoShoot -> "NoShoot"
        else -> throw IllegalArgumentException("Unknown penalty: $penalty")
    }

    private fun keyToPenalty
(key: String): Penalty = when (key) {
        "NoShoot" -> Penalty.NoShoot
        else -> throw IllegalArgumentException("Unknown penalty key: $key")
    }
}
