/*
 * File    : GatewayApplication.java (start class)
 * Module  : gateway
 * Role    : The single front door. Clients call port 9000, and the gateway sends each
 *           request to the right service. The routing is set in application.properties.
 */
package org.example.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// @SpringBootApplication marks the start class. Spring sets up the gateway and the Eureka client
// from the libraries listed in pom.xml, so no other annotation is needed.
@SpringBootApplication
public class GatewayApplication {

	/**
	 * Starts the gateway.
	 *
	 * @param args command line options, passed on to Spring
	 * Why it exists: Java needs a main method to start a program.
	 */
	public static void main(String[] args) {
		SpringApplication.run(GatewayApplication.class, args);
	}

}
