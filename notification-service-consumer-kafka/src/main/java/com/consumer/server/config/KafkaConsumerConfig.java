package com.consumer.server.config;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.util.backoff.FixedBackOff;

@Configuration
public class KafkaConsumerConfig {

    @Bean
    public DefaultErrorHandler errorHandler() {

        // Retry 3 times with 3 seconds gap
        FixedBackOff fixedBackOff = new FixedBackOff(3000L, 3);

        DefaultErrorHandler errorHandler =
                new DefaultErrorHandler((ConsumerRecord<?, ?> record, Exception exception) -> {

                    System.err.println("Final Failure After Retries");
                    System.err.println("Topic: " + record.topic());
                    System.err.println("Partition: " + record.partition());
                    System.err.println("Offset: " + record.offset());
                    System.err.println("Failed Message: " + record.value());
                    System.err.println("Reason: " + exception.getMessage());

                }, fixedBackOff);

        return errorHandler;
    }
}
