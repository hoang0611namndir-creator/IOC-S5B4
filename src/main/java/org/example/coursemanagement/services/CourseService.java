package org.example.coursemanagement.services;

import org.example.coursemanagement.models.Course;
import org.example.coursemanagement.repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository repository;

    @Autowired
    public CourseService(CourseRepository repository) {

        this.repository = repository;

    }

    public List<Course> findAllCourses() {

        return repository.findAll();

    }

    public Course findCourseById(Long id) {

        return repository.findById(id)

                .orElseThrow(() ->

                        new RuntimeException("Course not found"));

    }

}