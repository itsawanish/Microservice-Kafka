package com.producer.order.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.producer.order.dto.OrderRequest;
import com.producer.order.service.OrderService;
import com.producer.order.kafka.service.KafkaProducerService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class IoOrderService implements OrderService {

    @Autowired
    private KafkaProducerService kafkaProducerService;

    @Override
    public String createOrder(OrderRequest request) {

        System.out.println("IoOrderService.createOrder() :::::::::");

        String message = convertObjToJson(request);

        System.out.println("JSON message sending to Kafka ::: " + message);

        // send message to kafka
        kafkaProducerService.producerMessage("order-topic", message);

        System.out.println("MESSAGE SENT to KAFKA.....");

        return "Order Created";
    }

    private String convertObjToJson(OrderRequest order) {

        ObjectMapper mapper = new ObjectMapper();

        String json = null;

        try {
            json = mapper.writeValueAsString(order);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return json;
    }
}