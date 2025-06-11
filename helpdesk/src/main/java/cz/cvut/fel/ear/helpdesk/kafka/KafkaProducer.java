package cz.cvut.fel.ear.helpdesk.kafka;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@Slf4j
public class KafkaProducer {
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final String TOPIC = "helpdesk-logs";

    @Autowired
    public KafkaProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    /**
     * Sends a message to the Kafka topic with the specified log level and logger class.
     *
     * @param level        The log level (e.g., INFO, ERROR).
     * @param loggerClass  The class of the logger.
     * @param message      The message to be logged.
     */
    public void sendMessage(String level, Class<?> loggerClass, String message) {
        String formattedMessage = LogFormatter.formatJson(level, loggerClass.getName(), message);

        CompletableFuture<SendResult<String, String>> future = kafkaTemplate.send(TOPIC, formattedMessage);

        future.whenComplete((result, ex) -> {
            if (ex != null) {
                log.error("Unable to send message to kafka=[" +
                        message + "] due to : " + ex.getMessage());
            }
        });

    }


}
