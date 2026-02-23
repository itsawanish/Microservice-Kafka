package com.producer.order.service.impl;

import org.springframework.stereotype.Service;

import com.producer.order.dto.OrderRequest;
import com.producer.order.service.OrderService;
@Service
public class IoOrderService implements OrderService {
	
	public String createOrder(OrderRequest request) {
		
		System.out.println("IoOrderService.createOrder()::::::::");
		
		return "user service create orders";
	}

}
