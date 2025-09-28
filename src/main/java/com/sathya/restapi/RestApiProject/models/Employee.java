package com.sathya.restapi.RestApiProject.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Employee {


	   @Id
	    private Long id;
	    private String name;
	    private String dept;
	    private double salary;
	    private String gender;

	  

}
