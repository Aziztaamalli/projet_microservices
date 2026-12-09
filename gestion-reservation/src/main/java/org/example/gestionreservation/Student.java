/*
 * File    : Student.java (DTO = a simple box that carries data between services)
 * Module  : gestion-reservation
 * Role    : Receives the candidate sent by candidat-service. It is NOT saved in any database here.
 */
package org.example.gestionreservation;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

// @Getter makes Lombok write the methods that read each field.
@Getter
// @Setter makes Lombok write the methods that change each field. The JSON reader uses them.
@Setter
// @AllArgsConstructor creates a constructor with every field.
@AllArgsConstructor
// @NoArgsConstructor creates an empty constructor. The JSON reader needs it to create the object first.
@NoArgsConstructor
// @ToString writes toString(), so printing the object shows its values.
@ToString
// @JsonIgnoreProperties ignores JSON fields that this class does not have. Spring Data REST adds
// extras such as "_links" (and "_embedded" for lists). This makes sure they cause no error.
@JsonIgnoreProperties(ignoreUnknown = true)
public class Student {

	// Stays null: candidat-service does not put the id in its JSON by default.
	private Long id;
	// Last name. The field names must match the JSON names.
	private String nom;
	// First name.
	private String prenom;
	// Address.
	private String adresse;

}
