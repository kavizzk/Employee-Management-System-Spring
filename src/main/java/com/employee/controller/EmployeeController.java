package com.employee.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.employee.entity.Employee;
import com.employee.service.EmployeeService;
import com.employee.service.LeaveService;

import jakarta.validation.Valid;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private LeaveService leaveService;
    @GetMapping("/employees")
    public String getAllEmployees(@RequestParam(name = "page", defaultValue = "0") int page,Model model) {
        Page<Employee> employeePage = employeeService.getEmployees(page);
        model.addAttribute("employees", employeePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", employeePage.getTotalPages());
        return "employeeList";
    }
    @GetMapping("/addEmployee")
    public String addEmployeeForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "addEmployee";
    }
    @PostMapping("/saveEmployee")
    public String saveEmployee(@Valid @ModelAttribute("employee") Employee employee,BindingResult result,Model model) {
        if (result.hasErrors()) {
            return "addEmployee";
        }
        try {
            Employee savedEmployee = employeeService.saveEmployee(employee);
            model.addAttribute("employee", savedEmployee);
            return "employeeSuccess";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "addEmployee";
        }
    }
    @GetMapping("/editEmployee/{id}")
    public String editEmployee(@PathVariable("id") Integer id,Model model) {
        model.addAttribute("employee",employeeService.getEmployeeById(id));
        return "editEmployee";
    }
    @PostMapping("/updateEmployee")
    public String updateEmployee(@Valid @ModelAttribute("employee") Employee employee,BindingResult result,Model model) {
        if (result.hasErrors()) {
            return "editEmployee";
        }
        try {
            employeeService.updateEmployee(employee);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "editEmployee";
        }
        return "redirect:/employees";
    }
    @GetMapping("/deleteEmployee/{id}")
    public String deleteEmployee(@PathVariable("id") Integer id) {
        employeeService.deleteEmployee(id);
        return "redirect:/employees";
    }
    @GetMapping("/profile/{id}")
    public String profile(@PathVariable("id") Integer id, Model model) {
        Employee employee = employeeService.getEmployeeById(id);
        model.addAttribute("employee", employee);
        model.addAttribute("leaves", leaveService.getLeaveByEmployee(id));

        return "employeeProfile";
    }
    @GetMapping("/searchEmployee")
    public String searchEmployee(@RequestParam(name = "name") String name,Model model) {
        model.addAttribute("employees",employeeService.searchEmployee(name));
        return "employeeList";
    }
    @GetMapping("/sortByName")
    public String sortByName(Model model) {
        model.addAttribute("employees",employeeService.sortByName());
        return "employeeList";
    }
    @GetMapping("/sortBySalary")
    public String sortBySalary(Model model) {
        model.addAttribute("employees",employeeService.sortBySalary());
        return "employeeList";
    }
    @GetMapping("/sortByJoiningDate")
    public String sortByJoiningDate(Model model) {
        model.addAttribute("employees",employeeService.sortByJoiningDate());
        return "employeeList";
    }

}
