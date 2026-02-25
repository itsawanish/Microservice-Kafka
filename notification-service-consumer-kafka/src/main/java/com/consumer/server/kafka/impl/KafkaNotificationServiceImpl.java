package com.consumer.server.kafka.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.consumer.server.dto.NotificationDTO;
import com.consumer.server.kafka.KafkaNotificationService;
import com.consumer.server.service.NotificationService;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class KafkaNotificationServiceImpl implements KafkaNotificationService {

    @Autowired
    NotificationService notificationService;

    @Override
    @KafkaListener(topics = "new-order-topics", groupId = "new-order-groups")
    public void consumeMessage(String message) {

        try {
            ObjectMapper mapper = new ObjectMapper();

            NotificationDTO dto =
                    mapper.readValue(message, NotificationDTO.class);

            notificationService.saveNotification(dto);

            System.out.println("Received from Kafka: " + dto);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}