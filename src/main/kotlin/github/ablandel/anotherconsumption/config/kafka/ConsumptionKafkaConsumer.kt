package github.ablandel.anotherconsumption.config.kafka

import com.fasterxml.jackson.core.type.TypeReference
import com.fasterxml.jackson.databind.ObjectMapper
import github.ablandel.anotherconsumption.config.kafka.message.ConsumptionMessage
import github.ablandel.anotherconsumption.service.ConsumptionMessageHandler
import org.apache.kafka.clients.consumer.ConsumerRecord
import org.slf4j.LoggerFactory
import org.springframework.kafka.annotation.EnableKafkaRetryTopic
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.kafka.annotation.RetryableTopic
import org.springframework.scheduling.annotation.EnableScheduling
import org.springframework.stereotype.Component
import java.lang.invoke.MethodHandles

private val logger = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass())

@Component
@EnableScheduling
@EnableKafkaRetryTopic
class ConsumptionKafkaConsumer(
    private val messageHandler: ConsumptionMessageHandler,
    private val objectMapper: ObjectMapper,
) {
    @RetryableTopic
    @KafkaListener(
        topics = [$$"${kafka.topics.consumption}"],
    )
    private fun onConsumptionMessage(rawMessage: ConsumerRecord<*, String>) {
        val consumptionMessage =
            objectMapper.readValue(
                rawMessage.value(),
                object : TypeReference<ConsumptionMessage>() {},
            )
        if (logger.isDebugEnabled) {
            logger.debug("New consumption message received: {}", consumptionMessage)
        }
        messageHandler.onConsumptionMessage(consumptionMessage)
    }
}
