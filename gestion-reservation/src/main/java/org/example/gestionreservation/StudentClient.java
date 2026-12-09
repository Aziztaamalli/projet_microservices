/*
 * File    : StudentClient.java (Feign client)
 * Module  : gestion-reservation
 * Role    : The way this service calls candidat-service. We only declare the calls;
 *           Spring Cloud writes the HTTP code by itself.
 */
package org.example.gestionreservation;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// @FeignClient: "candidat-service" is the NAME written in Eureka, not a web address.
// Eureka gives the addresses of that name, and the calls are shared between the copies in turn.
@FeignClient(name = "candidat-service")
public interface StudentClient {

	/**
	 * Asks candidat-service for one candidate.
	 *
	 * @param id the number of the candidate
	 * @return the candidate as a Student object, built from the JSON answer
	 * Why it exists: we must check that the student exists before saving a reservation.
	 */
	// @GetMapping here means "send a GET request to this path" on candidat-service.
	@GetMapping("/candidats/{id}")
	// @PathVariable puts the value of id in the place of {id} in the path.
	Student getStudentById(@PathVariable("id") Long id);

	/**
	 * Asks which copy of candidat-service answers.
	 *
	 * @return the service name, port and hostname of that copy
	 * Why it exists: to prove that Feign calls are shared between the copies.
	 */
	@GetMapping("/api/instance")
	Map<String, String> getInstance();

}
