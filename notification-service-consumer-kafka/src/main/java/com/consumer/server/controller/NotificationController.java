package com.consumer.server.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/read")
public class NotificationController {
	
	@GetMapping("/notifications")
    public String showNotifications() {

        System.out.println("GET endpoint triggered.");
        System.out.println("Kafka messages are printed when received.");

        return "Check console for Kafka messages";
    }

}
