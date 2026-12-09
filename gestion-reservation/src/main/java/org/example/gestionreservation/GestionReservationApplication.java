/*
 * File    : GestionReservationApplication.java (start class)
 * Module  : gestion-reservation
 * Role    : Starts the reservation service, turns on Feign and adds sample data.
 */
package org.example.gestionreservation;

import java.time.LocalDate;
import java.util.stream.Stream;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

// @SpringBootApplication marks the start class. Spring sets up the app and looks for our classes in this package.
@SpringBootApplication
// @EnableFeignClients makes Spring find the @FeignClient interfaces and write their code.
// Without it, StudentClient would not exist and the app would not start.
@EnableFeignClients
public class GestionReservationApplication {

	/**
	 * Starts the reservation service.
	 *
	 * @param args command line options, passed on to Spring
	 * Why it exists: Java needs a main method to start a program.
	 */
	public static void main(String[] args) {
		SpringApplication.run(GestionReservationApplication.class, args);
	}

	/**
	 * Saves two reservations and prints all reservations in the console.
	 *
	 * @param repo the database access object, given by Spring
	 * @return a task that Spring runs once, right after startup
	 * Why it exists: the database is in memory and starts empty, so we need data to test with.
	 */
	// @Bean tells Spring to keep and manage the object that this method returns.
	@Bean
	ApplicationRunner start(ReservationRepo repo) {
		return args -> {
			// Order of values: id (null, the database chooses it), start date, end date, valid or not, student id.
			Stream.of(
				new Reservation(null, LocalDate.of(2026, 9, 1), LocalDate.of(2026, 9, 30), true, 1L),
				new Reservation(null, LocalDate.of(2026, 10, 1), LocalDate.of(2026, 10, 31), false, 2L)
			).forEach(reservation -> {
				repo.save(reservation);
			});
			repo.findAll().forEach(System.out::println);
		};
	}

}
