package com.example.docker_test.docker_test.controllers;
import com.example.docker_test.docker_test.models.Course;
import com.example.docker_test.docker_test.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;
    @Value("${app.message}")
    private String message;

    @Autowired
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<List<Course>> getCourses() {
        List<Course> books = courseService.getCourses();
        System.out.println("from "+this.message);
        return ResponseEntity.ok(books);
    }
}
