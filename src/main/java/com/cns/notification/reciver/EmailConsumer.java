package com.cns.notification.reciver;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class EmailConsumer {
	
	@RabbitListener(queues =  "email-queue")
	public void recive(String message) {
		System.out.println("Email : "+ message);
	}
}