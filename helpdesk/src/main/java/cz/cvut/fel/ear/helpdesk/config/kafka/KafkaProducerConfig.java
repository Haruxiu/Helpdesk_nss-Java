package cz.cvut.fel.ear.helpdesk.config.kafka;

import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;

import java.util.HashMap;
import java.util.Map;

/**
 * Configuration class for setting up Kafka producer-related beans.
 * This class defines the necessary configurations for producing messages
 * to a Kafka cluster by creating and configuring a {@link ProducerFactory}
 * and a {@link KafkaTemplate}.
 * <p>
 * The Kafka producer is configured to use String serialization for both keys
 * and values, and the Kafka server endpoint is set using a property from
 * the application's configuration.
 */
@Configuration
public class KafkaProducerConfig {
    @Value(value = "${spring.kafka.bootstrap-servers}")
    private String bootstrapServers;

    /**
     * Creates and configures a {@link ProducerFactory} bean for producing
     * messages to a Kafka cluster. This factory is configured to use String
     * serialization for both the keys and values of Kafka messages.
     *
     * @return a configured instance of {@link ProducerFactory} for String key and value serialization
     */
    @Bean
    public ProducerFactory<String, String> producerFactory() {
        Map<String, Object> configProps = new HashMap<>();
        configProps.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        configProps.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        configProps.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        return new DefaultKafkaProducerFactory<>(configProps);
    }

    /**
     * Provides a {@link KafkaTemplate} instance configured with a {@link ProducerFactory}.
     * The KafkaTemplate simplifies the operations of sending messages to a Kafka topic
     * by abstracting producer-related configurations and handling details like
     * serialization of keys and values.
     *
     * @return a configured {@link KafkaTemplate} instance for producing messages to Kafka.
     */
    @Bean
    public KafkaTemplate<String, String> kafkaTemplate() {
        return new KafkaTemplate<>(producerFactory());
    }
}
