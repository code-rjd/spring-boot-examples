package com.coderjd.practice.student.management.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
public class StudentServiceInterceptor implements HandlerInterceptor {
    private Logger logger = LoggerFactory.getLogger(StudentServiceInterceptor.class);
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        long startTime = System.currentTimeMillis();
        logger.info("inside the preHandle method");
        logger.info("Request url:", request.getRequestURL());
        logger.info("Request query string: {}", request.getQueryString());
        logger.info("Request START TIME: {}", startTime);
        request.setAttribute("startTime", startTime);
        return true;
    }

//    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable ModelAndView modelAndView) throws Exception {
//    }

    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable Exception ex) throws Exception {
    long startTime = (Long)request.getAttribute("startTime");
    logger.info("inside the afterCompletion method");
    logger.info("Total request processing time: {}", System.currentTimeMillis() - startTime);

    }
}
