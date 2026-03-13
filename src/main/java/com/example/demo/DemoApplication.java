package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		ApplicationContext ac =SpringApplication.run(DemoApplication.class, args);
		Laptop lp = ac.getBean(Laptop.class);
		System.out.println(lp.getCost());
		System.out.println(lp.getName());
		
		
	}

}
