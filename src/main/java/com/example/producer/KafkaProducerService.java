package com.example.producer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    private static final Logger log = LoggerFactory.getLogger(KafkaProducerService.class);

    private final KafkaTemplate<String, Order> kafkaTemplate;
    private final String topic = "test-topic";

    public KafkaProducerService(KafkaTemplate<String, Order> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrder(Order order) {
        try {
            kafkaTemplate.send(topic, order.getId(), order);
            log.info("Order sent to Kafka: {}", order);
        } catch (Exception e) {
            log.error("Failed to send order to Kafka", e);
        }
    }
}