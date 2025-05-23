package cz.cvut.fel.ear.helpdesk.kafka;

import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class KafkaProducer {
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final String TOPIC = "helpdesk-logs";
    @Autowired
    public KafkaProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
     public void sendMessage(String level, Class<?> loggerClass, String message) {
         log.info("Sending message to Kafka topic: " + TOPIC);
         String formattedMessage = LogFormatter.formatJson(level, loggerClass.getName(), message);
        kafkaTemplate.send(TOPIC, formattedMessage);
     }



}
