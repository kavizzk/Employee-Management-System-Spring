package com.employee.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
public class LeaveRequest {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	@NotNull(message="From Date is required")
	private LocalDate fromDate;

	@NotNull(message="To Date is required")
	private LocalDate toDate;

	@NotBlank(message="Reason is required")
	@Size(min=10,message="Reason should contain minimum 10 characters")
	private String reason;
	private Integer totalDays;
	private String status;

	@ManyToOne
	@JoinColumn(name = "employee_id")
	private Employee employee;

	public LeaveRequest() {
	}

	public LeaveRequest(Integer id, LocalDate fromDate, LocalDate toDate, String reason, Integer totalDays,
			String status, Employee employee) {
		this.id = id;
		this.fromDate = fromDate;
		this.toDate = toDate;
		this.reason = reason;
		this.totalDays = totalDays;
		this.status = status;
		this.employee = employee;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public LocalDate getFromDate() {
		return fromDate;
	}

	public void setFromDate(LocalDate fromDate) {
		this.fromDate = fromDate;
	}

	public LocalDate getToDate() {
		return toDate;
	}

	public void setToDate(LocalDate toDate) {
		this.toDate = toDate;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public Integer getTotalDays() {
		return totalDays;
	}

	public void setTotalDays(Integer totalDays) {
		this.totalDays = totalDays;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

}
