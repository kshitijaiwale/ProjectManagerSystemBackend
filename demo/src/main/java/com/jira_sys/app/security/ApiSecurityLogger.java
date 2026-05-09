package com.jira_sys.app.security;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

@Component
public class ApiSecurityLogger implements AuthenticationEntryPoint, AccessDeniedHandler {

    private static final Logger logger = LoggerFactory.getLogger(ApiSecurityLogger.class);

    // Store the last 100 blocked requests
    private final Queue<BlockedRequest> blockedRequests = new ConcurrentLinkedQueue<>();
    private static final int MAX_LOGS = 100;

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {
        logBlockage(request, 401, "Unauthorized: " + authException.getMessage());
        response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized");
    }

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException, ServletException {
        logBlockage(request, 403, "Forbidden: " + accessDeniedException.getMessage());
        response.sendError(HttpServletResponse.SC_FORBIDDEN, "Forbidden");
    }

    private void logBlockage(HttpServletRequest request, int status, String reason) {
        String ip = request.getRemoteAddr();
        String path = request.getRequestURI();
        logger.warn("API Blockage Detected - IP: {}, Path: {}, Status: {}, Reason: {}", ip, path, status, reason);
        
        blockedRequests.add(new BlockedRequest(ip, path, status, reason, LocalDateTime.now()));
        if (blockedRequests.size() > MAX_LOGS) {
            blockedRequests.poll(); // Remove oldest
        }
    }

    public Queue<BlockedRequest> getRecentBlockedRequests() {
        return blockedRequests;
    }

    public record BlockedRequest(String ip, String path, int status, String reason, LocalDateTime timestamp) {}
}
