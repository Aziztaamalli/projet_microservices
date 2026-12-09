/*
 * File    : StudentNotFoundException.java (our own error type)
 * Module  : gestion-reservation
 * Role    : The error raised when a reservation asks for a student that does not exist.
 */
package org.example.gestionreservation;

// RuntimeException: Java does not force every method to declare or catch this error.
// No HTTP status is linked to it, so the caller receives error 500 (not 404).
public class StudentNotFoundException extends RuntimeException {

	/**
	 * Creates the error with a clear message.
	 *
	 * @param id the student number that was not found
	 * Why it exists: the message says exactly which student is missing.
	 */
	public StudentNotFoundException(Long id) {
		// Give the message to the parent class. The text is in French: "Student not found".
		super("Student introuvable : id = " + id);
	}

}
