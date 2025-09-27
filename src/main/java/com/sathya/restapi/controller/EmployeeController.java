package com.sathya.restapi.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.restapi.models.Employee;
import com.sathya.restapi.repository.EmployeeRepository;
import com.sathya.restapi.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    private final EmployeeRepository employeeRepository;


    EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
	
	
	@GetMapping("/greet")
	public String greeting()
	{
		return "Welcome to REST APIs";
	}
	
	@Autowired 
	EmployeeService employeeService; 
	
	@PostMapping("/save")
	public ResponseEntity<Employee> saveEmployee(@RequestBody @Valid  Employee employee)
	{
		Employee savedEmployee = employeeService.SaveEmployeeData(employee);
		
		return ResponseEntity.status(HttpStatus.CREATED)
							 .header("info", "data saved successfully...")
							 .body(savedEmployee);
	}
		
		@GetMapping("/getAll")
		public ResponseEntity<List<Employee>> getAll()
		{
			List<Employee> employees = employeeService.getAllEmployees();
			
			return ResponseEntity.status(HttpStatus.OK)
								 .header("info", "data retrived successfully...")
								 .body(employees);
		}
			
		@GetMapping("/{id}")
		public ResponseEntity<Employee> getEmp(@PathVariable("id") Long id)
		{
			Employee employee = employeeService.getAllEmployeeById(id);
			return ResponseEntity.ok(employee);
			
		}
		
		@DeleteMapping("/{id}")
		public ResponseEntity<Employee> deleteEmp(@PathVariable("id") Long id)
		{
			employeeService.deleteEmpById(id);
			return ResponseEntity.noContent().build();
			
		}	
		
		
		@PutMapping("/{id}")
		public ResponseEntity<Employee> updateEmployee(@PathVariable("id") long id, @RequestBody Employee updateEmployeeDetails)
		{		
			Employee updatedEmployee = employeeService.updateEmployeeById(id, updateEmployeeDetails);
			return ResponseEntity.status(HttpStatus.OK)
								.header("info", "The data updated successfully")
								.body(updatedEmployee);
		}
		
		
		@PatchMapping("/{id}")
		public ResponseEntity<Employee> specficEmp(@PathVariable("id") Long id,@RequestBody Map<String, Object> updateEmployeeDetails)
		{

			Employee employee= employeeService.updateSpecificEmployee(id, updateEmployeeDetails);
			return ResponseEntity.status(HttpStatus.OK)
					             .header("info", "data updated succesfully")
					             .body(employee);
		}
		
		@PostMapping("/bulk")
		public ResponseEntity<List<Employee>> saveAll(@RequestBody @Valid List<Employee> emps)
		{
			List<Employee> employees = employeeService.saveAllEmployees(emps);
			return ResponseEntity.status(HttpStatus.CREATED)
								 .header("info", "Data saved successfully")
								 .body(employees);	
		}
		
		
		@GetMapping("/count")
		public ResponseEntity<Long> counting()
		{
			long count = employeeService.countEmployeee();
			return ResponseEntity.status(HttpStatus.OK)
								 .header("info", "Data counted successfully")
								 .body(count);
		}
		
		@DeleteMapping
		public ResponseEntity<Object> deleteAll()
		{
			employeeService.deleteAllEmployees();
			return ResponseEntity.noContent().build();
		}
		
		
		
}	
	
