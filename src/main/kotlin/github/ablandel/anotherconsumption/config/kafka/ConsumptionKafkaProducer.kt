package github.ablandel.anotherconsumption.config.kafka

import com.fasterxml.jackson.databind.ObjectMapper
import github.ablandel.anotherconsumption.config.kafka.message.ConsumptionMessage
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Component
import java.lang.invoke.MethodHandles
import java.time.Instant
import kotlin.random.Random

private val logger = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass())

@Component
class ConsumptionKafkaProducer(
    @param:Value($$"${kafka.topics.consumption}")
    private val consumptionTopic: String,
    @param:Value($$"${kafka.producer.consumption.device-ids}")
    private val deviceIds: List<String>,
    @param:Value($$"${kafka.producer.consumption.version}")
    private val version: String,
    @param:Value($$"${kafka.producer.consumption.max-value}")
    private val maxValue: Long,
    @param:Value($$"${kafka.producer.consumption.min-value}")
    private val minValue: Long,
    private val kafkaTemplate: KafkaTemplate<String, String>,
    private val objectMapper: ObjectMapper,
) {
    @Scheduled(fixedRateString = $$"${kafka.producer.consumption.schedule-rate-in-ms}")
    private fun generateConsumptionForDevices() {
        val now = Instant.now()
        deviceIds.forEach {
            if (logger.isDebugEnabled) {
                logger.debug("Generation of consumption for device with ID `{}` - timestamp: `{}`", it, now)
            }
            kafkaTemplate
                .send(
                    consumptionTopic,
                    it,
                    objectMapper.writeValueAsString(
                        ConsumptionMessage(
                            timestamp = now,
                            version = version,
                            deviceId = it,
                            value = Random.nextLong(minValue, maxValue),
                        ),
                    ),
                ).get()
        }
    }
}
