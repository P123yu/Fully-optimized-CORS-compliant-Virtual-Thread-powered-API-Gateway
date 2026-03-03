package com.cms.api_gateway;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class VirtualThreadLoggerFilter implements Filter {

    private static final Logger log = LoggerFactory.getLogger(VirtualThreadLoggerFilter.class);

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        Thread currentThread = Thread.currentThread();

        // Log the URI, the Thread Name, and a boolean confirming if it is a Virtual Thread
        log.info("Request: {} | Thread: {} | Is Virtual: {}",
                req.getRequestURI(),
                currentThread.getName(),
                currentThread.isVirtual()); // ✨ Java 21 method to check for virtual threads

        // Continue processing the request
        chain.doFilter(request, response);
    }
}