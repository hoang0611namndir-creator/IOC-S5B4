package org.example.coursemanagement.controllers;

import org.example.coursemanagement.dto.StudentCreateRequest;
import org.example.coursemanagement.models.Student;
import org.example.coursemanagement.response.ApiResponse;
import org.example.coursemanagement.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    @Autowired
    public StudentController(StudentService service){
        this.service=service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Student>>> getAll(){

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Success",
                        service.getAllStudents()
                )
        );

    }
    @PostMapping
    public ResponseEntity<ApiResponse<Void>> create(
            @RequestBody StudentCreateRequest request){

        service.createStudent(request);

        return ResponseEntity.status(HttpStatus.CREATED)

                .body(new ApiResponse<>(

                        true,

                        "Student created successfully",

                        null

                ));

    }

}