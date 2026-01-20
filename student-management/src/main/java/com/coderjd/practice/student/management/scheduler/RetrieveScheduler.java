package com.coderjd.practice.student.management.scheduler;

import com.coderjd.practice.student.management.StudentManagementApplication;
import com.coderjd.practice.student.management.model.Student;
import com.coderjd.practice.student.management.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import java.util.Map;

@Slf4j
@EnableScheduling
@Configuration
public class RetrieveScheduler {

    @Autowired
    private StudentService service;
@Scheduled(fixedDelay=1000, initialDelay = 1000)
// we can also use cron here instead of fixed delay
    public void retrieveStudent() {
        Map<Integer, Student> studentMap = service.retrieveStudents();
        if (studentMap.isEmpty()) {
            log.error("No students present in the db");
        } else {
            studentMap.entrySet().parallelStream().forEach(System.out::println);
        }
    }
}
