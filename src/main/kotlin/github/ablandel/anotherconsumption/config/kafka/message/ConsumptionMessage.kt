package github.ablandel.anotherconsumption.config.kafka.message

import github.ablandel.anotherconsumption.entity.ConsumptionDb
import github.ablandel.anotherconsumption.entity.ConsumptionId
import java.time.Instant

data class ConsumptionMessage(
    val timestamp: Instant,
    val version: String,
    val deviceId: String,
    val value: Long,
)

fun ConsumptionMessage.toDb(): ConsumptionDb =
    ConsumptionDb(
        id =
            ConsumptionId(
                timestamp = this.timestamp,
                deviceId = this.deviceId,
            ),
        value = this.value,
    )
