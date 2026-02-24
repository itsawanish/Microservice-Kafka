package com.consumer.server.kafka;

public interface KafkaNotificationService {
 
	void consumeMessage(String message);
}
