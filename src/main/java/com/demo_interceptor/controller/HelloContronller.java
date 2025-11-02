package com.demo_interceptor.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloContronller {

	@GetMapping("/hello")
	public String hello() throws InterruptedException {
		Thread.sleep(500);
		
		return "hello";
	}
	
}
