package com.vladislav.rental.web;

import com.vladislav.rental.service.AuditService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class AuditFilter extends OncePerRequestFilter {

    private final AuditService auditService;

    public AuditFilter(AuditService auditService) {
        this.auditService = auditService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // Выполнить запрос и затем при необходимости записать аудит (чтобы узнать статус)
        filterChain.doFilter(request, response);

        String method = request.getMethod();
        if ("POST".equalsIgnoreCase(method) || "PUT".equalsIgnoreCase(method) || "DELETE".equalsIgnoreCase(method)) {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String username = (auth != null && auth.isAuthenticated() && auth.getName() != null) ? auth.getName() : "anonymous";
            String path = request.getRequestURI();
            String params = buildParamsString(request.getParameterMap());
            auditService.record(username, method, path, params);
        }
    }

    private String buildParamsString(Map<String, String[]> parameterMap) {
        if (parameterMap == null || parameterMap.isEmpty()) return "";
        return parameterMap.entrySet().stream()
                .map(e -> e.getKey() + "=" + String.join(",", e.getValue()))
                .collect(Collectors.joining("&"));
    }
}
