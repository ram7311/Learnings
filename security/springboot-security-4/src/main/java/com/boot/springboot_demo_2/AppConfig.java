package com.boot.springboot_demo_2;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public FilterRegistrationBean<JwtFilter> filterFilterRegistrationBean(JwtUtil jwtUtil){
        FilterRegistrationBean<JwtFilter> filterRegistrationBean = new FilterRegistrationBean<>();
        filterRegistrationBean.setFilter(new JwtFilter(jwtUtil));
        filterRegistrationBean.addUrlPatterns("/api/private","/api/admin");
        return filterRegistrationBean;
    }
}
