package com.consumer.server.kafka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class NotificationServiceConsumerKafkaApplication {

	public static void main(String[] args) {
		SpringApplication.run(NotificationServiceConsumerKafkaApplication.class, args);
	}

}
