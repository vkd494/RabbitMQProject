package com.cns.notification.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cns.notification.service.NotificationProducer;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {
	
	@Autowired
	private NotificationProducer notificationProcedure;
	
	@PostMapping("/{type}")
	public String sendNotification(@PathVariable String type, @RequestBody String message) {
		notificationProcedure.send(type, message);
		return "Notification sent : " + message;
	}
}
