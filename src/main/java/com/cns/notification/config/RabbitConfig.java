package com.cns.notification.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class RabbitConfig {
	
	@Bean
	public DirectExchange notificationExchange() {
		return new DirectExchange("notification-exchange");
	}
	
	
	@Bean
	public Queue emailQueue() {
		return new Queue("email-queue", true); 
	}
	
	@Bean
	public Queue smsQueue() {
		return new Queue("sms-queue", true);
	}
	
	@Bean
	public Queue pushQueue() {
		return new Queue("push-queue", true);
	}
	
	@Bean
    public Binding emailBinding(Queue emailQueue, DirectExchange notificationExchange) {
        return BindingBuilder
                .bind(emailQueue)
                .to(notificationExchange)
                .with("email");
    }
	
	@Bean
	public Binding smsBinding(Queue smsQueue, DirectExchange smsExchange) {
		return BindingBuilder
				.bind(smsQueue)
				.to(smsExchange)
				.with("sms");
	}
	
	@Bean
	public Binding pushBinding(Queue pushQueue, DirectExchange pushExchange) {
		return BindingBuilder
				.bind(pushQueue)
				.to(pushExchange)
				.with("push");
	}
}
