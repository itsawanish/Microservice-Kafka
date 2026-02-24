package com.consumer.server.service.impl;


import org.springframework.stereotype.Service;

import com.consumer.server.dto.NotificationDTO;
import com.consumer.server.service.NotificationService;

@Service
public class NotificationServiceImpl implements NotificationService{
	
	
	 @Override
	    public void saveNotification(NotificationDTO dto) {
		 System.out.println("Notification Received:");
	        System.out.println("Item Name: " + dto.getItemName());
	        System.out.println("Description: " + dto.getItemDescrip());
	        System.out.println("Quantity: " + dto.getQuanty());
	        System.out.println("----------------------------------");
	    }
	
	

}
