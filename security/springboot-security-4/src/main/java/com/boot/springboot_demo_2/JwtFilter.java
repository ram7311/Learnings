package com.boot.springboot_demo_2;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class JwtFilter implements Filter {

    private JwtUtil jwtUtil;

    public JwtFilter(JwtUtil jwtUtil){
        this.jwtUtil = jwtUtil;
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest)servletRequest;
        HttpServletResponse response = (HttpServletResponse)servletResponse;

        String path = request.getRequestURI();

        if(path.startsWith("/api/public") || path.startsWith("/auth/login")){
            filterChain.doFilter(servletRequest,servletResponse);
            return;
        }
        String authorization = request.getHeader("Authorization");
        System.out.println("authorization ---> "+authorization);
        if(authorization != null){
          String token = authorization.substring(7);
            if( jwtUtil.validateToken(token) ){
                System.out.println("token -->"+token);
                filterChain.doFilter(servletRequest,servletResponse);
                return;
            }
        }
    }
}
