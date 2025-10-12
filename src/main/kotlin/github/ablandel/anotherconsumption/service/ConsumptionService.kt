package github.ablandel.anotherconsumption.service

import github.ablandel.anotherconsumption.dto.ConsumptionDto
import github.ablandel.anotherconsumption.dto.fromDb
import github.ablandel.anotherconsumption.repository.ConsumptionRepository
import org.springframework.stereotype.Service
import java.time.Instant

@Service
class ConsumptionService(
    private val consumptionRepository: ConsumptionRepository,
) {
    fun find(
        deviceId: String,
        start: Instant,
        end: Instant,
    ): List<ConsumptionDto> {
        val consumptions =
            consumptionRepository.findByIdDeviceIdAndIdTimestampBetween(
                deviceId,
                start,
                end,
            )
        return consumptions.map { it.fromDb() }
    }
}
