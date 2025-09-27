package com.sathya.restapi.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sathya.restapi.exception.EmployeeNotFoundException;
import com.sathya.restapi.exception.IllegalDepartmentArgumentException;
import com.sathya.restapi.models.Employee;
import com.sathya.restapi.repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	EmployeeRepository employeeRepository;


	public Employee SaveEmployeeData(Employee employee) {
		
		
		// 1. Department validation (case-insensitive)
		String dept = employee.getDept().trim();
		if (!(dept.equalsIgnoreCase("HR") ||
		      dept.equalsIgnoreCase("Developer") ||
		      dept.equalsIgnoreCase("Tester"))) {
		    throw new IllegalDepartmentArgumentException("Dept is not valid");
		}
        
     

        // 2. Department first letter capital check
        if (!Character.isUpperCase(dept.charAt(0))) {
            throw new IllegalDepartmentArgumentException("Dept must start with capital letter");
        }
        
        
        // 3. Salary rules
        double salary = employee.getSalary();

        // Bonus 10% if salary > 30,000
        if (salary > 30000) {
            salary += salary * 0.10;
        }

        // Deduct PF (5%)
        double pf = salary * 0.05;
        salary -= pf;

        // Deduct Tax (30%)
        double tax = salary * 0.30;
        salary -= tax;

        employee.setSalary(salary);
        
        
     // 4. Gender check (M / F)
        String gender = employee.getGender().trim().toLowerCase();
        if (gender.equals("male") || gender.equals("m")) {
            employee.setGender("M");
        } else if (gender.equals("female") || gender.equals("f")) {
            employee.setGender("F");
        } else {
            throw new RuntimeException("Gender must be Male/Female or M/F");
        }
        
		return employeeRepository.save(employee);	
	}

	
	
	public List<Employee> getAllEmployees() {
		List<Employee> employees = employeeRepository.findAll();
		return employees;
	}
	
	
	

	public Employee getAllEmployeeById(Long id) {
		Optional<Employee> optionalEmp = employeeRepository.findById(id);
		return optionalEmp.orElseThrow(() -> new EmployeeNotFoundException("The employee with id: "+id+"is not available"));
		
			
		
	}

	public void deleteEmpById(Long id) {
		if(employeeRepository.existsById(id))
		{
			employeeRepository.deleteById(id);
		}
		else
		{
			throw new EmployeeNotFoundException("The employee id: "+id+" not found");
			
		}
	}

	public Employee updateEmployeeById(long id, Employee updateEmployeeDetails) {
		//Get Employee by id
				Optional<Employee> optionalEmployee = employeeRepository.findById(id);
				Employee  existingEmployee = optionalEmployee.orElseThrow(() -> new EmployeeNotFoundException("The employee with id: "+id+"is not found"));
				
				//update the employee
				existingEmployee.setName(updateEmployeeDetails.getName());
				existingEmployee.setSalary(updateEmployeeDetails.getSalary());
				existingEmployee.setDept(updateEmployeeDetails.getDept());
				existingEmployee.setGender(updateEmployeeDetails.getGender());
				
				//save the updated employee
				return employeeRepository.save(existingEmployee);
				
			}
	
public Employee updateSpecificEmployee(Long id, Map<String, Object> updateEmployeeDetails) {
		
		Optional<Employee> optEmp=employeeRepository.findById(id);
		Employee existedEmp= optEmp.orElseThrow(() -> new RuntimeException("Employee with id " + id + " not found"));
		updateEmployeeDetails.forEach((k, v) -> {
			switch(k){
		case "name":existedEmp.setName((String)v);
					break;
		case "salary":existedEmp.setSalary((Double)v);
					break;
		case "dept":existedEmp.setDept((String)v);
					break;
		case "gender":existedEmp.setGender((String)v);
					break;
		default: throw new IllegalArgumentException("Argument is not correct");
		}}); 
		return employeeRepository.save(existedEmp);
	
	}

public List<Employee> saveAllEmployees(List<Employee> emps) {
	
	List<Employee> employees = employeeRepository.saveAll(emps);
	return employees;
	
	
}

public long countEmployeee() {
	long count = employeeRepository.count();
	return count;
}

public void deleteAllEmployees() {
	employeeRepository.deleteAll();
	
}
}
