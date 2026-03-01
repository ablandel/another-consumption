package github.ablandel.anotherconsumption.entity

import jakarta.persistence.EmbeddedId
import jakarta.persistence.Entity
import jakarta.persistence.Table

@Entity(name = "consumption")
@Table(name = "consumption")
class ConsumptionDb(
    @EmbeddedId
    val id: ConsumptionId,
    val value: Long,
)
