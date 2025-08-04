package com.micro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ClientGreetings3Application {

	public static void main(String[] args) {
		SpringApplication.run(ClientGreetings3Application.class, args);
	}

}
