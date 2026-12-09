/*
 * File    : ReservationService.java (business rules)
 * Module  : gestion-reservation
 * Role    : Checks the student with candidat-service, then saves the reservation.
 */
package org.example.gestionreservation;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import feign.FeignException;
import lombok.RequiredArgsConstructor;

// @Service marks the class that holds the business rules. Spring creates one object of it.
@Service
// @RequiredArgsConstructor writes a constructor for all "final" fields. Spring uses it to give
// those objects to this class (constructor injection), so we do not need @Autowired.
@RequiredArgsConstructor
public class ReservationService {

	// The remote calls to candidat-service.
	private final StudentClient studentClient;
	// The database access for reservations.
	private final ReservationRepo reservationRepository;

	/**
	 * Creates and saves a reservation, only if the student exists.
	 *
	 * @param studentId the number of the student
	 * @param yearUniv  the university year. It is received but not used or saved today.
	 * @param startDate first day
	 * @param endDate   last day (no check that it comes after startDate)
	 * @return the saved reservation, now with its id
	 * @throws StudentNotFoundException if candidat-service says the student does not exist
	 * Why it exists: it keeps the rules apart from the web layer (the controller).
	 */
	public Reservation createReservation(Long studentId, String yearUniv, LocalDate startDate, LocalDate endDate) {
		// 1. Vérifier que l'étudiant existe via Feign
		// (Step 1: check that the student exists, by calling candidat-service.)
		Student student;
		try {
			student = studentClient.getStudentById(studentId);
		} catch (FeignException.NotFound e) {
			// This catches only HTTP 404 (not found) from candidat-service.
			// Other problems, such as the service being down, are not caught here.
			throw new StudentNotFoundException(studentId);
		}
		// Print the answer, to show in the logs that the remote call worked.
		System.out.println("Student reçu du MS Student : " + student);

		// 2. Créer la réservation
		// (Step 2: build the reservation.)
		Reservation res = new Reservation();
		res.setStudentId(studentId);
		res.setStartDate(startDate);
		res.setEndDate(endDate);
		// A new reservation is marked as valid, because the student was found.
		res.setEstValide(true);

		// 3. Sauvegarder
		// (Step 3: save it. The database gives it an id.)
		return reservationRepository.save(res);
	}
}
