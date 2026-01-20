package com.coderjd.practice.student.management.config;

import com.coderjd.practice.student.management.interceptor.StudentServiceInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class InterceptorConfig implements WebMvcConfigurer {
    @Autowired
    private StudentServiceInterceptor studentServiceInterceptor;

    public void addInterceptor(InterceptorRegistry registry){
        registry.addInterceptor(studentServiceInterceptor);
    }
}
