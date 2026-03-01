package github.ablandel.anotherconsumption.config.kafka

import github.ablandel.anotherconsumption.config.kafka.message.ConsumptionMessage
import github.ablandel.anotherconsumption.service.ConsumptionMessageHandler
import org.apache.kafka.clients.consumer.ConsumerRecord
import org.slf4j.LoggerFactory
import org.springframework.kafka.annotation.EnableKafkaRetryTopic
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.kafka.annotation.RetryableTopic
import org.springframework.kafka.support.Acknowledgment
import org.springframework.scheduling.annotation.EnableScheduling
import org.springframework.stereotype.Component
import tools.jackson.core.JacksonException
import tools.jackson.core.type.TypeReference
import tools.jackson.databind.json.JsonMapper
import java.lang.invoke.MethodHandles

private val logger = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass())

@Component
@EnableScheduling
@EnableKafkaRetryTopic
class ConsumptionKafkaConsumer(
    private val messageHandler: ConsumptionMessageHandler,
    private val jsonMapper: JsonMapper,
) {
    @RetryableTopic(
        exclude = [JacksonException::class],
    )
    @KafkaListener(
        topics = [$$"${kafka.topics.consumption}"],
    )
    private fun onConsumptionMessage(
        rawMessage: ConsumerRecord<*, String>,
        acknowledgment: Acknowledgment,
    ) {
        val consumptionMessage =
            jsonMapper.readValue(
                rawMessage.value(),
                object : TypeReference<ConsumptionMessage>() {},
            )
        if (logger.isDebugEnabled) {
            logger.debug("New consumption message received: {}", consumptionMessage)
        }
        messageHandler.onConsumptionMessage(consumptionMessage)
        acknowledgment.acknowledge()
    }
}
