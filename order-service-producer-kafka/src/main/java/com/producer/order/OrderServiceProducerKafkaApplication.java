package com.producer.order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class OrderServiceProducerKafkaApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrderServiceProducerKafkaApplication.class, args);
	}

}
