package com.ecom.ecom_backend.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class JwtFilter implements Filter {

    private JwtUtil jwtUtil;

    public JwtFilter(JwtUtil jwtUtil){
        this.jwtUtil = jwtUtil;
    }


    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest)servletRequest;
        HttpServletResponse response = (HttpServletResponse)servletResponse;

        String uri = request.getRequestURI();
        System.out.println("uri --> "+uri);

        // Allow all CORS headers
        response.setHeader("Access-Control-Allow-Origin", "http://localhost:5173");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Authorization, Content-Type");
        response.setHeader("Access-Control-Allow-Credentials", "true");

        // Allow preflight
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            response.setStatus(HttpServletResponse.SC_OK);
            return;
        }
        if(uri.equals("/login") || uri.equals("/auth")){
            filterChain.doFilter(servletRequest, servletResponse);
            return;
        }
        String bearerToken = request.getHeader("Authorization"); // Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJyYW0iLCJpYXQiOjE3NDczNjkwMTUsImV4cCI6MTc0NzM3MjYxNX0.qZRJM5RFUxkxUTB7R0qNcDCxygMgFQmc13r6Qgeq5xQ
        if(bearerToken != null) {
            String token = bearerToken.substring(7);
            System.out.println("token only --> " + token);
            if (jwtUtil.validateToken(token)) {
                filterChain.doFilter(servletRequest, servletResponse);
                return;
            }
        }
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED );

    }
}
