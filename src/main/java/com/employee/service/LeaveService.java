package com.employee.service;

import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import com.employee.entity.LeaveRequest;
import com.employee.repository.LeaveRepository;
@Service
public class LeaveService {
	@Autowired
	private LeaveRepository leaveRepository;
	public LeaveRequest applyLeave(LeaveRequest leaveRequest) {
		List<LeaveRequest> leaves = leaveRepository.findByEmployeeId(leaveRequest.getEmployee().getId());
		for (LeaveRequest leave : leaves) {
			if ("REJECTED".equals(leave.getStatus())) {
				continue;
			}
			if (leaveRequest.getFromDate().compareTo(leave.getToDate()) <= 0 && leaveRequest.getToDate().compareTo(leave.getFromDate()) >= 0) {
				throw new RuntimeException("Leave dates overlap");
			}
		}
		int days = (int) ChronoUnit.DAYS.between(
				leaveRequest.getFromDate(),
				leaveRequest.getToDate()) + 1;
		if (days > 30) {
			throw new RuntimeException("Leave cannot exceed 30 days");
		}
		leaveRequest.setTotalDays(days);
		leaveRequest.setStatus("PENDING");
		return leaveRepository.save(leaveRequest);
	}
	public LeaveRequest updateLeave(LeaveRequest leaveRequest) {
		LeaveRequest oldLeave=leaveRepository.findById(leaveRequest.getId()).orElse(null);
		if(oldLeave!=null && "APPROVED".equals(oldLeave.getStatus())) {
			throw new RuntimeException("Approved leave cannot be edited");
		}
		int days = (int) ChronoUnit.DAYS.between(leaveRequest.getFromDate(), leaveRequest.getToDate()) + 1;
		leaveRequest.setTotalDays(days);
		return leaveRepository.save(leaveRequest);
	}
	public void cancelLeave(Integer id) {
		leaveRepository.deleteById(id);
	}
	public LeaveRequest getLeaveById(Integer id) {
		return leaveRepository.findById(id).orElse(null);
	}
	public List<LeaveRequest> getAllLeaves() {
		return leaveRepository.findAll();
	}
	public List<LeaveRequest> getLeaveByStatus(String status) {
		return leaveRepository.findByStatus(status);
	}
	public List<LeaveRequest> getLeaveByEmployee(Integer id) {
		return leaveRepository.findByEmployeeId(id);
	}
	public void approveLeave(Integer id) {
		LeaveRequest leave = leaveRepository.findById(id).orElse(null);
		if (leave != null) {
			leave.setStatus("APPROVED");
			leaveRepository.save(leave);
		}
	}
	public void rejectLeave(Integer id) {
		LeaveRequest leave = leaveRepository.findById(id).orElse(null);
		if (leave != null) {
			leave.setStatus("REJECTED");
			leaveRepository.save(leave);
		}
	}
	public long pendingLeaves() {
		return leaveRepository.countByStatus("PENDING");
	}
	public Page<LeaveRequest> getLeaves(int page){
		return leaveRepository.findAll(PageRequest.of(page,5));
	}
	public long approvedLeaves() {
	    return leaveRepository.countByStatus("Approved");
	}

}
