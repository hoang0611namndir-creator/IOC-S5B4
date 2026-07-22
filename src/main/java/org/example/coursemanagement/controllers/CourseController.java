package org.example.coursemanagement.controllers;

import org.example.coursemanagement.dto.CourseCreateRequest;
import org.example.coursemanagement.dto.CourseUpdateRequest;
import org.example.coursemanagement.response.ApiResponse;
import org.example.coursemanagement.services.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService service;

    @Autowired
    public CourseController(CourseService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<org.example.coursemanagement.models.Course>> getAll(){

        return ResponseEntity.ok(service.findAllCourses());

    }
    @PostMapping
    public ResponseEntity<ApiResponse<Void>> create(
            @RequestBody CourseCreateRequest request){

        service.createCourse(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        true,
                        "Course created successfully",
                        null
                ));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> update(
            @PathVariable Long id,
            @RequestBody CourseUpdateRequest request){

        service.updateCourse(id,request);

        return ResponseEntity.ok(

                new ApiResponse<>(

                        true,

                        "Course updated successfully",

                        null

                )

        );

    }

}
