package com.employee.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.employee.entity.LeaveRequest;
import com.employee.service.EmployeeService;
import com.employee.service.LeaveService;

import jakarta.validation.Valid;

@Controller
public class LeaveController {

    @Autowired
    private LeaveService leaveService;

    @Autowired
    private EmployeeService employeeService;
    @GetMapping("/leaveForm/{id}")
    public String leaveForm(@PathVariable("id") Integer id, Model model) {
        LeaveRequest leave = new LeaveRequest();
        leave.setEmployee(employeeService.getEmployeeById(id));
        model.addAttribute("leave", leave);
        return "leaveForm";
    }
    @PostMapping("/applyLeave")
    public String applyLeave(@Valid @ModelAttribute("leave") LeaveRequest leave,BindingResult result,Model model) {
        if (result.hasErrors()) {
            return "leaveForm";
        }
        try {
            leaveService.applyLeave(leave);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "leaveForm";
        }
        return "redirect:/leaveHistory/" + leave.getEmployee().getId();
    }
    @GetMapping("/leaveHistory/{id}")
    public String leaveHistory(@PathVariable("id") Integer id,Model model) {
        model.addAttribute("leaves",leaveService.getLeaveByEmployee(id));
        return "leaveHistory";
    }
    @GetMapping("/leaveRequests")
    public String leaveRequests(@RequestParam(name = "page", defaultValue = "0") int page,Model model) {
        Page<LeaveRequest> leavePage = leaveService.getLeaves(page);
        model.addAttribute("leaves", leavePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", leavePage.getTotalPages());
        return "leaveRequests";
    }

}
