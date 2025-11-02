package com.demo_interceptor.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class User {

	@GetMapping("/user/home")
	public String userHome() {
		return "user/home";
	}
	
}
