package com.producer.order.service;

import org.springframework.stereotype.Service;

import com.producer.order.dto.OrderRequest;

@Service
public interface OrderService {
	
	public String createOrder(OrderRequest reuest);
	

}
