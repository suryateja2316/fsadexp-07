package com.example.courseapi.controller;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

import com.example.courseapi.model.Course;
import com.example.courseapi.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    // View all
    @GetMapping
    public ResponseEntity<List<Course>> getCourses() {
        return new ResponseEntity<>(service.getAllCourses(), HttpStatus.OK);
    }

    // Add course
    @PostMapping
    public ResponseEntity<Course> addCourse(@RequestBody Course course) {

        Course c = service.addCourse(course);
        return new ResponseEntity<>(c, HttpStatus.CREATED);
    }

    // Update course
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable int id, @RequestBody Course course) {

        Course updated = service.updateCourse(id, course);

        if (updated == null)
            return new ResponseEntity<>("Course not found", HttpStatus.NOT_FOUND);

        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable int id) {

        boolean removed = service.deleteCourse(id);

        if (!removed)
            return new ResponseEntity<>("Course not found", HttpStatus.NOT_FOUND);

        return new ResponseEntity<>("Deleted successfully", HttpStatus.OK);
    }

    // Search
    @GetMapping("/search/{title}")
    public ResponseEntity<List<Course>> search(@PathVariable String title) {

        return new ResponseEntity<>(service.searchByTitle(title), HttpStatus.OK);
    }
}