package com.employee.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.employee.entity.AssetRequest;

public interface AssetRepository extends JpaRepository<AssetRequest,Integer>{
	List<AssetRequest> findByStatus(String status);
	List<AssetRequest> findByEmployeeId(Integer id);
	List<AssetRequest> findByRequestDateBetween(LocalDate startDate,LocalDate endDate);
	long countByStatus(String status);
}
