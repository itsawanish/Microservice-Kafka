package com.producer.order.service.kafka.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.producer.order.kafka.service.KafkaProducerService;

@Service
public class KafkaProducerImplService implements KafkaProducerService {
	@Autowired
	private KafkaTemplate<String, String> kafkaTemplate;

	@Override
	public void producerMessage(String topic, int partition, String key, String message) {

		kafkaTemplate.send(topic, partition, key, message).whenComplete((result, ex) -> {
			
			if (ex == null) {
				System.out.println("Sent to partition: " + result.getRecordMetadata().partition());
				
			} else {
				System.err.println("Kafka failed: " + ex.getMessage());
			}
		});
	}
}