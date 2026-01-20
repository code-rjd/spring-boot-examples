package com.coderjd.practice.student.management.filter;


import jakarta.servlet.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.IOException;
@Component
public class SimpleFilter implements Filter {
private Logger logger = LoggerFactory.getLogger(SimpleFilter.class);
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
    logger.info("Request received from: {}", servletRequest.getRemoteHost());
    logger.info("Request received for address: {}", servletRequest.getRemoteAddr());
    }

    @Override
    public void destroy() {
        Filter.super.destroy();
    }
}
