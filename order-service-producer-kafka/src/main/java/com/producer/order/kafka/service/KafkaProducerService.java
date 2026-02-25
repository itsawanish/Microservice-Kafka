package com.producer.order.kafka.service;

public interface KafkaProducerService {
	void producerMessage(String topic,
            int partition,
            String key,
            String message);

}
