package com.employee.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.employee.service.AssetService;
import com.employee.service.EmployeeService;
import com.employee.service.LeaveService;

@Controller
public class AdminController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private LeaveService leaveService;

    @Autowired
    private AssetService assetService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("employees", employeeService.getAllEmployees().size());

        model.addAttribute("pendingLeaves", leaveService.pendingLeaves());

        model.addAttribute("approvedLeaves", leaveService.approvedLeaves());

        model.addAttribute("pendingAssets", assetService.pendingAssets());

        model.addAttribute("deliveredAssets", assetService.deliveredAssets());

        model.addAttribute("rejectedRequests", assetService.rejectedAssets());

        return "adminDashboard";
    }
    @GetMapping("/admin/leaveRequests")
    public String leaveRequests(Model model) {

        model.addAttribute("leaves", leaveService.getAllLeaves());

        return "leaveRequests";
    }
    @GetMapping("/approveLeave/{id}")
    public String approveLeave(@PathVariable("id") Integer id) {

        leaveService.approveLeave(id);

        return "redirect:/admin/leaveRequests";
    }
    @GetMapping("/rejectLeave/{id}")
    public String rejectLeave(@PathVariable("id") Integer id) {

        leaveService.rejectLeave(id);

        return "redirect:/admin/leaveRequests";
    }
    @GetMapping("/admin/assetRequests")
    public String assetRequests(Model model) {

        model.addAttribute("assets", assetService.getAllAssets());

        return "assetRequests";
    }
    @GetMapping("/approveAsset/{id}")
    public String approveAsset(@PathVariable("id") Integer id) {

        assetService.approveAsset(id);

        return "redirect:/admin/assetRequests";
    }
    @GetMapping("/rejectAsset/{id}")
    public String rejectAsset(@PathVariable("id") Integer id) {

        assetService.rejectAsset(id);

        return "redirect:/admin/assetRequests";
    }
    @GetMapping("/deliverAsset/{id}")
    public String deliverAsset(@PathVariable("id") Integer id) {

        assetService.deliverAsset(id);

        return "redirect:/admin/assetRequests";
    }

}
