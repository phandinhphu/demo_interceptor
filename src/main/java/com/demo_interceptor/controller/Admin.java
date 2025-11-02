package com.demo_interceptor.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Admin {
	
	@GetMapping("/admin/dashboard")
	public String dashboard() {
		return "admin/dashboard";
	}
	
}
