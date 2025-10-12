package github.ablandel.anotherconsumption.resource

import github.ablandel.anotherconsumption.dto.ConsumptionDto
import github.ablandel.anotherconsumption.service.ConsumptionService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.time.Instant

@RestController
class ConsumptionResource(
    private val consumptionService: ConsumptionService,
) {
    @GetMapping("/v1/raw/consumptions")
    fun find(
        @RequestParam("deviceId") deviceId: String,
        @RequestParam("start") start: Instant,
        @RequestParam("end") end: Instant,
    ): List<ConsumptionDto> =
        consumptionService.find(
            deviceId,
            start,
            end,
        )
}
