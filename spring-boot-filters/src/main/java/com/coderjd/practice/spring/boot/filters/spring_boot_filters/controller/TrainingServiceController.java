package com.coderjd.practice.spring.boot.filters.spring_boot_filters.controller;

import com.coderjd.practice.spring.boot.filters.spring_boot_filters.domain.Training;
import com.coderjd.practice.spring.boot.filters.spring_boot_filters.service.TrainingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.List;

@RestController
public class TrainingServiceController implements HandlerInterceptor {
    private static final Logger logger = LoggerFactory.getLogger(TrainingServiceController.class);

    @Autowired
    private TrainingService service;

    // CORS support
    @RequestMapping(value = "/training")
    public ResponseEntity<List<Training>> getTrainings() {
        logger.info("/training request got invoked..inside the controller");
        return new ResponseEntity<List<Training>>(service.retrieveTrainings(), HttpStatus.OK);
    }

    @CrossOrigin(origins = "http://localhost:8080")
    @PostMapping(value = "/training")
    public ResponseEntity<String> addTraining(@RequestParam(name = "name") String name, @RequestParam(name = "duration") int duration, @RequestParam(name = "prerequisite") String prerequisite) {
        logger.info("/addTraining request got invoked..inside the controller");
        Training training = new Training(name, duration, prerequisite);
        return new ResponseEntity<String>(service.storeTraining(training) ? "Training added to list" : "Training NOT added to list", HttpStatus.CREATED);
    }

    @DeleteMapping(value = "/training/{id}")
    @CrossOrigin(origins = "http://localhost:8080")
    public ResponseEntity<String> removeTraining(@PathVariable("id") int id) {
        logger.info("/removeTraining request got invoked..inside the controller");
        return new ResponseEntity<String>(service.deleteTraining(id) ? "Training removed from list" : "Training NOT removed from list", HttpStatus.OK);
    }

    @GetMapping(value = "/training/{id}")
    @CrossOrigin(origins = "http://localhost:8080")
    public ResponseEntity<String> search(@PathVariable("id") int id) {
        logger.info("/search request got invoked..inside the controller");
        return new ResponseEntity<String>(service.search(id).toString(), HttpStatus.OK);
    }
}
