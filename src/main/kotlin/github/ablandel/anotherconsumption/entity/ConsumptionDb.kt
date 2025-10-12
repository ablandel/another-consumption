package github.ablandel.anotherconsumption.entity

import jakarta.persistence.EmbeddedId
import jakarta.persistence.Entity

@Entity(name = "consumption")
class ConsumptionDb(
    @EmbeddedId
    val id: ConsumptionId,
    val value: Long,
)
