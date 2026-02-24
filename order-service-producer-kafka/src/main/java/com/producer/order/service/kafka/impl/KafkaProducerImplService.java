package com.producer.order.service.kafka.impl;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.producer.order.kafka.service.KafkaProducerService;

@Service
public class KafkaProducerImplService implements KafkaProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    // Constructor Injection (Best Practice)
    public KafkaProducerImplService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void producerMessage(String topic, String message) {

        kafkaTemplate.send(topic, message)
                .whenComplete((result, ex) -> {
                    if (ex == null) {
                        System.out.println("Message sent successfully");
                    } else {
                        System.out.println("Message failed: " + ex.getMessage());
                    }
                });
    }
}