package codeberg.bmonty.scorecat.data.local.impl.db

import androidx.room.TypeConverter
import codeberg.bmonty.scorecat.data.api.Power
import codeberg.bmonty.scorecat.data.api.StageType
import codeberg.bmonty.scorecat.data.api.TargetType
import codeberg.bmonty.scorecat.data.api.Penalty

class Converters {

    @TypeConverter
    fun fromStageType(value: StageType): String = value.name

    @TypeConverter
    fun toStageType(value: String): StageType = StageType.valueOf(value)

    @TypeConverter
    fun fromTargetType(value: TargetType): String = value.name

    @TypeConverter
    fun toTargetType(value: String): TargetType = TargetType.valueOf(value)

    @TypeConverter
    fun fromPower(value: Power): String = value.name

    @TypeConverter
    fun toPower(value: String): Power = Power.valueOf(value)

    @TypeConverter
    fun fromPenalty(value: Penalty): String = value.name

    @TypeConverter
    fun toPenalty(value: String): Penalty = Penalty.valueOf(value)
}
