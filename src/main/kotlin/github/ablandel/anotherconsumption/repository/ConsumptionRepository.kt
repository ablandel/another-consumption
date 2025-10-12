package github.ablandel.anotherconsumption.repository

import github.ablandel.anotherconsumption.entity.ConsumptionDb
import github.ablandel.anotherconsumption.entity.ConsumptionId
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.time.Instant

@Repository
interface ConsumptionRepository : JpaRepository<ConsumptionDb, ConsumptionId> {
    fun findByIdDeviceIdAndIdTimestampBetween(
        deviceId: String,
        start: Instant,
        end: Instant,
    ): List<ConsumptionDb>
}
