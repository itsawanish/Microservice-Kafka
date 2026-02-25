package com.producer.order.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.producer.order.dto.OrderRequest;
import com.producer.order.entity.Order;
import com.producer.order.kafka.service.KafkaProducerService;
import com.producer.order.repo.OrderRepository;
import com.producer.order.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private KafkaProducerService kafkaProducerService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public String createOrder(OrderRequest request) {

        System.out.println("OrderServiceImpl.createOrder() :::::::::");

        Order order = new Order();
        order.setItemName(request.getItemName());
        order.setItemDescrip(request.getItemDescrip());
        order.setQuanty(request.getQuanty());
        order.setStatus(request.getStatus());

        //Save and store returned entity
        Order savedOrder = orderRepository.save(order);
        System.out.println("Order saved to database");

        try {
            String message = objectMapper.writeValueAsString(request);

            int partition = 0;

            switch (savedOrder.getStatus()) {
                case SUCCESS:
                    partition = 0;
                    break;
                case PENDING:
                    partition = 1;
                    break;
                case FAILED:
                    partition = 2;
                    break;
            }

            kafkaProducerService.producerMessage(
                    "new-order-topics",
                    partition,
                    null,
                    message
            );

            System.out.println("Message sent to Kafka partition: " + partition);

        } catch (Exception e) {
            e.printStackTrace();
            return "Kafka failed";
        }

        return "Order saved and event published";
    }
}