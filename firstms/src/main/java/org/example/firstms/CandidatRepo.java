/*
 * File    : CandidatRepo.java (repository = database access)
 * Module  : firstms (candidat-service)
 * Role    : Reads and writes candidates, and also publishes them over HTTP.
 */
package org.example.firstms;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

// @RepositoryRestResource makes web addresses from this interface by itself, with no controller class.
// We get GET, POST, PUT, PATCH and DELETE on /candidats. "path" chooses that address name.
@RepositoryRestResource(path = "candidats")
// CrudRepository gives ready methods (save, findAll, findById, delete). Candidat = the type, Long = the id type.
// Spring writes the code of this interface when the app starts.
public interface CandidatRepo extends CrudRepository<Candidat, Long> {
	// No methods needed - Spring Data REST handles it
}
