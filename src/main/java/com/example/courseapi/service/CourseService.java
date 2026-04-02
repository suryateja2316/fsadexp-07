package com.example.courseapi.service;

import java.util.*;
import org.springframework.stereotype.Service;
import com.example.courseapi.model.Course;

@Service
public class CourseService {

    List<Course> courses = new ArrayList<>();

    public List<Course> getAllCourses() {
        return courses;
    }

    public Course addCourse(Course c) {
        courses.add(c);
        return c;
    }

    public Course updateCourse(int id, Course c) {

        for (Course course : courses) {
            if (course.getCourseId() == id) {
                course.setTitle(c.getTitle());
                course.setDuration(c.getDuration());
                course.setFee(c.getFee());
                return course;
            }
        }
        return null;
    }

    public boolean deleteCourse(int id) {

        return courses.removeIf(c -> c.getCourseId() == id);
    }

    public List<Course> searchByTitle(String title) {

        List<Course> result = new ArrayList<>();

        for (Course c : courses) {
            if (c.getTitle().equalsIgnoreCase(title)) {
                result.add(c);
            }
        }
        return result;
    }
}