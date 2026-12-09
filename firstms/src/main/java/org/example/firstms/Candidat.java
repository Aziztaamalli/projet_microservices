/*
 * File    : Candidat.java (entity = a class saved in the database)
 * Module  : firstms (candidat-service)
 * Role    : Describes one candidate. Each object is one row of the candidate table.
 */
package org.example.firstms;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// @Entity tells JPA (the database layer) to store this class in a table.
@Entity
// @Data makes Lombok write the getters, setters, toString, equals and hashCode, so we do not type them.
@Data
// @AllArgsConstructor creates a constructor with every field. We use it for the sample data.
@AllArgsConstructor
// @NoArgsConstructor creates an empty constructor. JPA needs it to build objects from database rows.
@NoArgsConstructor
public class Candidat {
	// @Id marks the primary key: the value that identifies one row.
	@Id
	// The database gives the next number by itself (1, 2, 3...).
	// Note: Spring Data REST does not put this id in its JSON by default. It is only in the link URL.
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	// Last name.
	private String nom;
	// First name.
	private String prenom;
	// Address.
	private String adresse;
}
