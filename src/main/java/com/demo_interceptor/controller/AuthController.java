package com.demo_interceptor.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.demo_interceptor.model.User;

@Controller
public class AuthController {
	
	private List<User> users = List.of(
			new User("admin", "admin123", "ADMIN"),
			new User("user", "user123", "USER")
	);
	
	@GetMapping("/login")
	public String login() {
		return "login";
	}
	
	@PostMapping("/login")
	public String doLogin(String username, String password, HttpServletRequest request) {
		System.out.println("Đang xử lý đăng nhập cho người dùng: " + username);
		System.out.println("Mật khẩu nhận được: " + password);
		for (User user : users) {
			if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
				request.getSession().setAttribute("user", user.getUsername());
				request.getSession().setAttribute("role", user.getRole());
				
				if ("ADMIN".equals(user.getRole())) {
					return "redirect:/admin/dashboard";
				} else {
					return "redirect:/user/home";
				}
			}
		}
		
		request.setAttribute("error", "Tên đăng nhập hoặc mật khẩu không đúng!");
		return "login";
	}
	
}
