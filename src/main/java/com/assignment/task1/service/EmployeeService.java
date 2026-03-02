package com.assignment.task1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.assignment.task1.entity.Employee;
import com.assignment.task1.repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	private final EmployeeRepository repository;
	
	public EmployeeService(EmployeeRepository repository) {
		this.repository=repository;
	}
	
	public Employee saveEmployee(Employee employee) {
		return repository.save(employee);
	}
	public List<Employee> fetchAllEmployee(){
		return repository.findAll();
	}
	public Employee getEmployeeById(int id) {
		return repository.findById(id).orElse(null);
	}
	public void deleteById(int id) {
		repository.deleteById(id);
	}
	public List<Employee> findByName(String name){
		return repository.findEmpByName(name);
	}
	public List<Employee> findByDept(String dept){
		return repository.findEmpByDept(dept);
	}
	public Employee findByPhone(long phone) {
		return repository.findEmpByPhone(phone);
	}
	public Employee findByEmail(String email) {
		return repository.findEmpByEmail(email);
	}
//	public List<Employee> findBySal(String dept) {
//		return repository.findEmpBySal(dept);
//	}
	
}
