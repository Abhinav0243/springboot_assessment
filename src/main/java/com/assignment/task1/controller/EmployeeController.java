package com.assignment.task1.controller;

import java.util.List;

import org.aspectj.lang.annotation.DeclareMixin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.assignment.task1.entity.Employee;
import com.assignment.task1.service.EmployeeService;

@RestController
@RequestMapping("/api")
public class EmployeeController {
	private final EmployeeService service;
	
	public EmployeeController(EmployeeService service) {
		this.service=service;
	}
	
	@PostMapping("/employees")
	public Employee saveEmployee(@RequestBody Employee employee) {
		return service.saveEmployee(employee);
    }
	@GetMapping("/employees")
	public List<Employee> getAll(){
		return service.fetchAllEmployee();
	}
	@GetMapping("/employees/id")
	public Employee getById(@RequestParam int id) {
		return service.getEmployeeById(id);
	}
	@DeleteMapping("/employees")
	public String delEmp(@RequestParam int id) {
		service.deleteById(id);
		return "Student with id "+id+" is deleted";
	}
	@GetMapping("/employees/search/name")
	public List<Employee> getEmployeeByName(@RequestParam String name) {
		return service.findByName(name);
	}
	@GetMapping("/employees/search/dept")
	public List<Employee> getEmployeeByDept(@RequestParam String dept){
		return service.findByDept(dept);
	}
	@GetMapping("/employees/search/phone")
	public Employee getEmployeeByPhone(@RequestParam long phone) {
		return service.findByPhone(phone);
	}
	@GetMapping("/employees/search/email")
	public Employee getEmployeeByEmail(@RequestParam String email) {
		return service.findByEmail(email);
	}
//	@GetMapping("/employees/search/range")
//	public List<Employee> getRange(@RequestParam String dept){
//		return service.findBySal(dept);
//	}
}
