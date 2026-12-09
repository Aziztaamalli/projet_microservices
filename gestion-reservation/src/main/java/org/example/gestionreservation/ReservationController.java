/*
 * File    : ReservationController.java (controller = answers HTTP requests)
 * Module  : gestion-reservation
 * Role    : The web door of the service: create a reservation and test the load sharing.
 */
package org.example.gestionreservation;

import java.time.LocalDate;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

// @RestController says this class handles HTTP requests and sends back data (JSON), not web pages.
@RestController
// @RequestMapping puts /reservations in front of every address of this class.
@RequestMapping("/reservations")
// @RequiredArgsConstructor writes a constructor for the "final" fields.
// Spring uses it to give us those objects, without @Autowired.
@RequiredArgsConstructor
public class ReservationController {

	// The business rules.
	private final ReservationService reservationService;
	// Used only by the load sharing test below.
	private final StudentClient studentClient;

	/**
	 * Calls candidat-service through Feign and returns its answer.
	 *
	 * @return the service name, port and hostname of the copy that answered
	 * Why it exists: calling it many times shows that the two copies answer in turn.
	 */
	// @GetMapping runs this method for GET /reservations/instance-test.
	@GetMapping("/instance-test")
	public Map<String, String> instanceTest() {
		return studentClient.getInstance();
	}

	/**
	 * Creates a reservation.
	 *
	 * @param studentId the number of the student
	 * @param yearUniv  the university year (passed on, but not saved today)
	 * @param startDate first day, written as 2026-09-01
	 * @param endDate   last day, same format
	 * @return the saved reservation, sent back as JSON
	 * Why it exists: it checks the student first, which the automatic repository address cannot do.
	 */
	// @PostMapping runs this method for POST /reservations. POST is used to create data.
	@PostMapping
	public Reservation createReservation(
			// @RequestParam reads the value from the address, for example ?studentId=1
			@RequestParam Long studentId,
			@RequestParam String yearUniv,
			@RequestParam String startDate,
			@RequestParam String endDate) {

		return reservationService.createReservation(
				studentId,
				yearUniv,
				// Turn the text into a date. A wrong format causes an error.
				LocalDate.parse(startDate),
				LocalDate.parse(endDate)
		);
	}
}
