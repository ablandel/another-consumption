package github.ablandel.anotherconsumption.service

import github.ablandel.anotherconsumption.config.kafka.message.ConsumptionMessage
import github.ablandel.anotherconsumption.config.kafka.message.toDb
import github.ablandel.anotherconsumption.repository.ConsumptionRepository
import org.springframework.stereotype.Service

@Service
class ConsumptionMessageHandler(
    private val consumptionRepository: ConsumptionRepository,
) {
    fun onConsumptionMessage(consumptionMessage: ConsumptionMessage) {
        val consumptionDb = consumptionMessage.toDb()
        consumptionRepository.save(consumptionDb)
    }
}
