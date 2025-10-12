package github.ablandel.anotherconsumption.dto

import github.ablandel.anotherconsumption.entity.ConsumptionDb
import github.ablandel.anotherconsumption.entity.ConsumptionId
import java.time.Instant

data class ConsumptionDto(
    val timestamp: Instant,
    val deviceId: String,
    val value: Long,
)

fun ConsumptionDto.toDb(): ConsumptionDb =
    ConsumptionDb(
        id =
            ConsumptionId(
                timestamp = this.timestamp,
                deviceId = this.deviceId,
            ),
        value = this.value,
    )

fun ConsumptionDb.fromDb(): ConsumptionDto =
    ConsumptionDto(
        timestamp = this.id.timestamp,
        deviceId = this.id.deviceId,
        value = this.value,
    )
