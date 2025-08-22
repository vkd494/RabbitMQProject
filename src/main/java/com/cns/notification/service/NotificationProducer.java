package com.cns.notification.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificationProducer {
	
	@Autowired
	private RabbitTemplate rabbitTemplate;
	
	public void send(String type, String message) {
		rabbitTemplate.convertAndSend("notification-exchange",type,message);
		System.out.println("Sent "+type + ": "+ message);
	}
}
