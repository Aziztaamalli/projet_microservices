/*
 * File    : EurekaServerApplication.java (start class)
 * Module  : eurekaServer
 * Role    : Runs the "phone book" of the project. Every service writes its name and
 *           address here, so the others can find it by name.
 */
package org.example.eurekaserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

// @SpringBootApplication marks the start class. Spring sets up the app by itself from the libraries it finds.
@SpringBootApplication
// @EnableEurekaServer turns this app into the Eureka registry. Without it, this is just an empty web app.
@EnableEurekaServer
public class EurekaServerApplication {

	/**
	 * Starts the Eureka server.
	 *
	 * @param args command line options, passed on to Spring
	 * Why it exists: Java needs a main method to start a program. It must run before the other services.
	 */
	public static void main(String[] args) {
		SpringApplication.run(EurekaServerApplication.class, args);
	}

}
