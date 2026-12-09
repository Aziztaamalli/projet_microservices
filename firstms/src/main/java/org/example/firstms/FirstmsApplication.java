/*
 * File    : FirstmsApplication.java (start class)
 * Module  : firstms (service name: candidat-service)
 * Role    : Starts the service that manages candidates (students) and adds sample data.
 */
package org.example.firstms;

import java.util.stream.Stream;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

// @SpringBootApplication marks the start class. Spring sets up the app and looks for our classes in this package.
@SpringBootApplication
public class FirstmsApplication {

	/**
	 * Starts the candidate service.
	 *
	 * @param args command line options, passed on to Spring
	 * Why it exists: Java needs a main method to start a program.
	 */
	public static void main(String[] args) {
		SpringApplication.run(FirstmsApplication.class, args);
	}

	/**
	 * Saves two candidates and prints all candidates in the console.
	 *
	 * @param repo the database access object, given by Spring
	 * @return a task that Spring runs once, right after startup
	 * Why it exists: the database is in memory and starts empty, so we need data to test with.
	 */
	// @Bean tells Spring to keep and manage the object that this method returns.
	@Bean
	ApplicationRunner start(CandidatRepo repo) {
		return args -> {
			// The id is null because the database chooses it (1, then 2).
			Stream.of(
				new Candidat(null, "Rihab", "Idoudi", "Tunis"),
				new Candidat(null, "Ahmed", "Mrabet", "Tunis")
			).forEach(candidat -> {
				repo.save(candidat);
			});
			repo.findAll().forEach(System.out::println);
		};
	}

}
