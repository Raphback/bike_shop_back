package com.ecommerce.bikeshop.security;

import com.ecommerce.bikeshop.service.JwtService;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.IOException;

public class AuthenticationFilter implements Filter {

    @Autowired
    private JwtService jwtService;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        String requestURI = httpRequest.getRequestURI();

        // 1. Autoriser l'accès public à l'authentification et à la console H2
        if (requestURI.startsWith("/api/auth/login") || requestURI.startsWith("/h2-console")) {
            chain.doFilter(request, response);
            return;
        }

        // 2. Protéger les endpoints API
        if (requestURI.startsWith("/api/")) {
            // Le client doit fournir un header "Authentication"
            String authHeader = httpRequest.getHeader("Authentication");

            if (authHeader == null || !jwtService.isTokenValid(authHeader)) {
                httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                httpResponse.setContentType("application/json");
                httpResponse.getWriter().write(
                        "{\"error\": \"Unauthorized\", \"message\": \"Valid JWT token required in 'Authentication' header. Get one at POST /api/auth/login\"}");
                return;
            }
        }

        chain.doFilter(request, response);
    }
}
