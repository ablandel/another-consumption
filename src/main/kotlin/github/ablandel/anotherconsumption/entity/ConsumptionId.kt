package github.ablandel.anotherconsumption.entity

import jakarta.persistence.Embeddable
import java.io.Serializable
import java.time.Instant

@Embeddable
data class ConsumptionId(
    val timestamp: Instant,
    val deviceId: String,
) : Serializable
