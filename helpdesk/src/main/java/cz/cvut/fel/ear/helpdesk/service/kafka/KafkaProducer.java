package cz.cvut.fel.ear.helpdesk.service.kafka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducer {
    private final KafkaTemplate<String, String> kafkaTemplate;
    private static final String TOPIC = "app-logs";

    @Autowired
    public KafkaProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
     public void sendMessage(String level, String loggerClass, String message) {
         String formattedMessage = String.format(level, loggerClass, message);
        kafkaTemplate.send(TOPIC, formattedMessage);
     }
}
