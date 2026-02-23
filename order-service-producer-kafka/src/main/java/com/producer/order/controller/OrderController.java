package com.producer.order.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.producer.order.dto.OrderRequest;
import com.producer.order.service.OrderService;


@RestController
@RequestMapping("/orders")
public class OrderController {
	@Autowired
	OrderService orderService;
	
	@PostMapping("/place")
	public String placeOrder(@RequestBody OrderRequest order) {
		System.out.println("OrderController.placeOrder():::::");
		
		String response=orderService.createOrder(order);
		
		
		
		
		return response;
		
		
	}

}
