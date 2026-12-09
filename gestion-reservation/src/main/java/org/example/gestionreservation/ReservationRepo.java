/*
 * File    : ReservationRepo.java (repository = database access)
 * Module  : gestion-reservation
 * Role    : Reads and writes reservations, and also publishes them over HTTP.
 */
package org.example.gestionreservation;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

// @RepositoryRestResource makes web addresses (GET, POST, PUT, PATCH, DELETE) from this interface,
// with no controller class. Known limit here: ReservationController also uses /reservations,
// so POST goes to the controller and GET on the whole list answers 405 (not allowed).
@RepositoryRestResource(path = "reservations")
// CrudRepository gives ready methods (save, findAll, findById, delete). Reservation = type, Long = id type.
// Spring writes the code of this interface when the app starts.
public interface ReservationRepo extends CrudRepository<Reservation, Long> {
}
