package com.employee.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.employee.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>{
	List<Employee> findByDepartment(String department);
	List<Employee> findByDesignation(String designation);
	List<Employee> findBySalaryGreaterThan(Double salary);
	List<Employee> findByNameContaining(String name);
	boolean existsByEmail(String email);
	List<Employee> findByDepartmentAndDesignation(String department,String designation);

}
