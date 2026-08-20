package com.employee.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import com.employee.entity.Employee;
import com.employee.repository.EmployeeRepository;

import org.springframework.data.domain.Sort;

@Service
public class EmployeeService {
	@Autowired
	private EmployeeRepository employeeRepository;
	public Employee saveEmployee(Employee employee) {

		if(employeeRepository.existsByEmail(employee.getEmail())) {
			throw new RuntimeException("Email already exists");
		}

		return employeeRepository.save(employee);	
	}
	public Employee updateEmployee(Employee employee) {
		Employee oldEmployee =employeeRepository.findById(employee.getId()).orElse(null);
		if(oldEmployee != null && !oldEmployee.getEmail().equals(employee.getEmail()) &&
		   employeeRepository.existsByEmail(employee.getEmail())) {
			throw new RuntimeException("Email already exists");
		}
		return employeeRepository.save(employee);
	}
	public void deleteEmployee(Integer id) {
		employeeRepository.deleteById(id);
	}
	public Employee getEmployeeById(Integer id) {
		return employeeRepository.findById(id).orElse(null);
	}
	public List<Employee> getAllEmployees() {
		return employeeRepository.findAll();
	}
	public List<Employee> getEmployeesByDepartment(String department) {
		return employeeRepository.findByDepartment(department);
	}
	public List<Employee> getEmployeesByDesignation(String designation) {
		return employeeRepository.findByDesignation(designation);
	}
	public List<Employee> getEmployeesBySalary(Double salary) {
		return employeeRepository.findBySalaryGreaterThan(salary);
	}
	public List<Employee> searchEmployee(String name) {
		return employeeRepository.findByNameContaining(name);
	}
	public boolean emailExists(String email) {
		return employeeRepository.existsByEmail(email);
	}
	public List<Employee> getDepartmentAndDesignation(String department, String designation) {
		return employeeRepository.findByDepartmentAndDesignation(department, designation);
	}
	public List<Employee> sortByName() {
		return employeeRepository.findAll(Sort.by(Sort.Direction.ASC, "name"));
	}

	public List<Employee> sortBySalary() {
		return employeeRepository.findAll(Sort.by(Sort.Direction.ASC, "salary"));
	}

	public List<Employee> sortByJoiningDate() {
		return employeeRepository.findAll(Sort.by(Sort.Direction.ASC, "joiningDate"));
	}
	public Page<Employee> getEmployees(int pageNo) {
		return employeeRepository.findAll(PageRequest.of(pageNo, 5));
	}

}
