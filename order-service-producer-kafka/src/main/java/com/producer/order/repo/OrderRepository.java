package com.producer.order.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.producer.order.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
