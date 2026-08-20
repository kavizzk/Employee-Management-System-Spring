package com.employee.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController{
	@GetMapping("/")
	public String home() {
		return "home";
	}
	@GetMapping("/employee")
	public String employeeDashboard(){
		return "employeeDashboard";
	}
	@GetMapping("/admin")
	public String adminDashboard(){
		return "adminDashboard";
	}

}
