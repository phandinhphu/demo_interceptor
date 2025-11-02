package com.demo_interceptor.interceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.servlet.HandlerInterceptor;

public class AuthInterceptor implements HandlerInterceptor {

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {

		String uri = request.getRequestURI();
	    String contextPath = request.getContextPath();
	    String path = uri.substring(contextPath.length());
	    
		// Bỏ qua xác thực cho các endpoint public
		if (path.startsWith("/public") || path.startsWith("/actuator") || path.startsWith("/hello")
				|| path.startsWith("/login") || path.startsWith("/resources") || path.startsWith("/static")
				|| path.startsWith("/css") || path.startsWith("/js") || path.startsWith("/images")) {
			return true;
		}

		Object user = request.getSession().getAttribute("user");

		if (user == null) {
			response.sendRedirect(request.getContextPath() + "/login");
			return false;
		}

		String role = (String) request.getSession().getAttribute("role");
		if (path.startsWith("/admin") && !"ADMIN".equals(role)) {
			response.setStatus(HttpServletResponse.SC_FORBIDDEN);
			response.getWriter().write("403 - No Permission");
			return false;
		}

		return true;
	}

}
