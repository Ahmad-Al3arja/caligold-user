package com.caligolddrive.caligolddrive.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Configuration
public class RateLimitingConfig {
    
    @Bean
    public OncePerRequestFilter rateLimitingFilter() {
        return new RateLimitingFilter();
    }
    
    private static class RateLimitingFilter extends OncePerRequestFilter {
        private final ConcurrentHashMap<String, AtomicInteger> requestCounts = new ConcurrentHashMap<>();
        private final int MAX_REQUESTS_PER_MINUTE = 60;
        
        @Override
        protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, 
                                      FilterChain filterChain) throws ServletException, IOException {
            
            String clientIp = getClientIpAddress(request);
            String key = clientIp + ":" + System.currentTimeMillis() / 60000; // Per minute window
            
            AtomicInteger requests = requestCounts.computeIfAbsent(key, k -> new AtomicInteger(0));
            
            if (requests.incrementAndGet() > MAX_REQUESTS_PER_MINUTE) {
                response.setStatus(429); // Too Many Requests
                response.getWriter().write("{\"error\":\"Rate limit exceeded\"}");
                return;
            }
            
            // Clean up old entries
            requestCounts.entrySet().removeIf(entry -> 
                !entry.getKey().endsWith(String.valueOf(System.currentTimeMillis() / 60000)));
            
            filterChain.doFilter(request, response);
        }
        
        private String getClientIpAddress(HttpServletRequest request) {
            String xForwardedFor = request.getHeader("X-Forwarded-For");
            if (xForwardedFor != null && !xForwardedFor.isEmpty()) {
                return xForwardedFor.split(",")[0].trim();
            }
            return request.getRemoteAddr();
        }
    }
} 