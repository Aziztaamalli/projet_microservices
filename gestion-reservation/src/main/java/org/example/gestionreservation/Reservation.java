/*
 * File    : Reservation.java (entity = a class saved in the database)
 * Module  : gestion-reservation
 * Role    : Describes one reservation. Each object is one row of the reservation table.
 */
package org.example.gestionreservation;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// @Entity tells JPA (the database layer) to store this class in a table.
@Entity
// @Data makes Lombok write the getters, setters, toString, equals and hashCode.
@Data
// @AllArgsConstructor creates a constructor with every field. We use it for the sample data.
@AllArgsConstructor
// @NoArgsConstructor creates an empty constructor. JPA needs it, and ReservationService uses it too.
@NoArgsConstructor
public class Reservation {
	// @Id marks the primary key: the value that identifies one row.
	@Id
	// The database gives the next number by itself.
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idReservation;
	// First day of the reservation.
	private LocalDate startDate;
	// Last day of the reservation.
	private LocalDate endDate;
	// true if the reservation is valid.
	private boolean estValide;
	// Only the student's id, not the whole student. The student lives in another service with
	// its own database, so the two tables cannot be linked directly.
	private Long studentId;
}
