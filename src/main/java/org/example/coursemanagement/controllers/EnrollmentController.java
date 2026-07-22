package org.example.coursemanagement.controllers;

import org.example.coursemanagement.dto.StudentEnrollmentRequest;
import org.example.coursemanagement.response.ApiResponse;
import org.example.coursemanagement.services.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students-enrollments")
public class EnrollmentController {

    private final EnrollmentService service;

    @Autowired
    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> enrollStudent(
            @RequestBody StudentEnrollmentRequest request) {

        try {

            service.enrollStudent(
                    request.getStudentId(),
                    request.getCourseId());

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(
                            true,
                            "Student enrolled successfully",
                            null
                    ));

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(
                            false,
                            e.getMessage(),
                            null
                    ));
        }
    }
}