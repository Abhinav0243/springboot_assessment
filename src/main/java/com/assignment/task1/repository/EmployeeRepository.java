package com.assignment.task1.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.assignment.task1.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer>{
	
	List<Employee> findEmpByName(String name);
	
	@Query("select e from Employee e where e.dept=:dept")
	List<Employee> findEmpByDept(String dept);
	
	Employee findEmpByPhone(long phone);
	
	Employee findEmpByEmail(String email);
	
	@Query("select e from Employee e where e.sal between :min and :max")
	List<Employee> findEmpBySal(double min,double max);
}
