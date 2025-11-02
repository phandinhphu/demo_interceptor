package com.demo_interceptor.interceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

public class LoggingInterceptor implements HandlerInterceptor {

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		long startTime = System.currentTimeMillis();
		request.setAttribute("startTime", startTime);
		
		System.out.println("================================");
		System.out.println("Logging Interceptor: Incoming request data - URL: " + request.getRequestURL());
		System.out.println("Logging Interceptor: Start Time: " + startTime);
		System.out.println("HTTP Method: " + request.getMethod());
		System.out.println("================================");

		return true;
	}
	
	@Override
	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
			ModelAndView modelAndView) throws Exception {

		System.out.println("================================");
		System.out.println("Logging Interceptor: Controller processing completed: " + handler.toString());
		System.out.println("================================");
	}
	
	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex)
			throws Exception {
		long startTime = (Long) request.getAttribute("startTime");
		long endTime = System.currentTimeMillis();
		
		System.out.println("================================");
		System.out.println("Logging Interceptor: Request URL: " + request.getRequestURL());
		System.out.println("Logging Interceptor: End Time: " + endTime);
		System.out.println("Logging Interceptor: Total Time Taken: " + (endTime - startTime) + " ms");
		System.out.println("================================");
	}
	
}
