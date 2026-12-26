package com.example.SpringBootCoreDemo_1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBootCoreDemo1Application {

	public static void main(String[] args) {
		ApplicationContext context =
				SpringApplication.run(SpringBootCoreDemo1Application.class, args);

		OrderService orderService = context.getBean(OrderService.class);
		orderService.placeOrder();
	}

}
