package com.employee.repository;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.employee.entity.LeaveRequest;
public interface LeaveRepository extends JpaRepository<LeaveRequest, Integer>{
	List<LeaveRequest> findByStatus(String status);
	List<LeaveRequest> findByEmployeeId(Integer integer);
	List<LeaveRequest> findByFromDateBetween(LocalDate fromDate, LocalDate toDate);
	long countByStatus(String status);

}
