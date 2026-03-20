package com.ncm.product;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import de.codecentric.boot.admin.server.config.EnableAdminServer;

@SpringBootApplication
@EnableAdminServer
public class AdminServersApplication {

	public static void main(String[] args) {
		SpringApplication.run(AdminServersApplication.class, args);
	}

}
