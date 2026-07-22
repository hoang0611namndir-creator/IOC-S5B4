package org.example.coursemanagement.services;

import org.example.coursemanagement.dto.CourseCreateRequest;
import org.example.coursemanagement.dto.CourseUpdateRequest;
import org.example.coursemanagement.models.Course;
import org.example.coursemanagement.models.Instructor;
import org.example.coursemanagement.repositories.CourseRepository;
import org.example.coursemanagement.repositories.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;


    @Autowired
    public CourseService(CourseRepository courseRepository, InstructorRepository instructorRepository) {
        this.courseRepository = courseRepository;

        this.instructorRepository = instructorRepository;
    }

    public List<Course> findAllCourses() {

        return courseRepository.findAll();

    }

    public Course findCourseById(Long id) {

        return courseRepository.findById(id)

                .orElseThrow(() ->

                        new RuntimeException("Course not found"));

    }
    public void createCourse(CourseCreateRequest request){

        Instructor instructor =
                instructorRepository.findById(request.getInstructorId())
                        .orElseThrow(() ->
                                new RuntimeException("Instructor not found"));

        Course course = new Course();

        course.setTitle(request.getTitle());
        course.setStatus(request.getStatus());
        course.setInstructor(instructor);

        courseRepository.save(course);


    }
    public void updateCourse(Long id,
                             CourseUpdateRequest request){

        Course course =
                courseRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Course not found"));

        Instructor instructor =
                instructorRepository.findById(request.getInstructorId())
                        .orElseThrow(() ->
                                new RuntimeException("Instructor not found"));

        course.setTitle(request.getTitle());
        course.setStatus(request.getStatus());
        course.setInstructor(instructor);

        courseRepository.save(course);

    }
    }