package org.example.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class LoggingFilter extends OncePerRequestFilter {

    private static final AtomicLong requestCounter = new AtomicLong(0);

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        long requestId = requestCounter.incrementAndGet();

        try {
            MDC.put("requestId", String.valueOf(requestId));
            MDC.put("api", request.getRequestURI());
            filterChain.doFilter(request, response);

        } finally {
            MDC.put("status", String.valueOf(response.getStatus()));
            logger.info("Request completed");
            MDC.clear();
        }
    }
}
