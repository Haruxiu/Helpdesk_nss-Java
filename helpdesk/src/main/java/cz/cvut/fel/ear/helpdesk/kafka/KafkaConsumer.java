package cz.cvut.fel.ear.helpdesk.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {
    private static final Logger LOGGER = LoggerFactory.getLogger(KafkaConsumer.class);
//    @KafkaListener(topics = "app-logs", groupId = "log-consumer-group")
//    public void listen(String message) {
//        LOGGER.info("Received message: {}", message);
//    }
}
