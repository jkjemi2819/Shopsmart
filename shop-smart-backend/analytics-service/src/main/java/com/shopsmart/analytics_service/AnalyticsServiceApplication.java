package com.shopsmart.analytics_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;  // 🔥 ADD THIS

@SpringBootApplication
@EnableFeignClients   // 🔥 THIS FIXES YOUR ERROR
public class AnalyticsServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(AnalyticsServiceApplication.class, args);
	}

}