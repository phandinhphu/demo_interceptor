package com.demo_interceptor.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import com.demo_interceptor.interceptor.AuthInterceptor;
import com.demo_interceptor.interceptor.LoggingInterceptor;

@Configuration
@EnableWebMvc
@ComponentScan(basePackages = "com.demo_interceptor")
public class WebConfig implements WebMvcConfigurer {
	
	@Bean
	public InternalResourceViewResolver viewResolver() {
		InternalResourceViewResolver resolver = new InternalResourceViewResolver();
		resolver.setPrefix("/WEB-INF/views/");
		resolver.setSuffix(".jsp");
		return resolver;
	}
	
	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		registry.addInterceptor(new LoggingInterceptor())
				.addPathPatterns("/**")
				.excludePathPatterns("/resources/**", "/static/**", "/css/**", "/js/**", "/images/**");
		
		registry.addInterceptor(new AuthInterceptor())
				.addPathPatterns("/**")
				.excludePathPatterns("/public/**", "/actuator/**", "/hello", "/login", 
						"/resources/**", "/static/**", "/css/**", "/js/**", "/images/**");
	}
	
}
