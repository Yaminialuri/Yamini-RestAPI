package com.sathya.restapi.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
	
	
	@NotBlank(message = "Name cannot be blank")
    @Size(min = 2, max = 50, message = "Name must be between 2–50 characters")
    private String name;

    @NotNull(message = "Salary is required")
    @Positive(message = "Salary must be positive")
    @Min(value = 1000, message = "Salary must be at least 1000")
    private Double salary;

    @NotBlank(message = "Department cannot be blank")
    @Size(min = 2, max = 30, message = "Department must be between 2–30 characters")
    private String dept;

    @NotBlank(message = "Gender cannot be blank")
    private String gender;
}
