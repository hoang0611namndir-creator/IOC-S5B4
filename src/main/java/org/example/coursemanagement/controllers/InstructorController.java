package org.example.coursemanagement.controllers;

import org.example.coursemanagement.dto.InstructorCreateRequest;
import org.example.coursemanagement.models.Instructor;
import org.example.coursemanagement.response.ApiResponse;
import org.example.coursemanagement.services.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instructors")
public class InstructorController {

    private final InstructorService service;

    @Autowired
    public InstructorController(InstructorService service) {

        this.service = service;

    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructor>>> getAll() {

        return ResponseEntity.ok(

                new ApiResponse<>(

                        true,

                        "Success",

                        service.findAllInstructors()

                )

        );

    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> getById(
            @PathVariable Long id) {

        try {

            return ResponseEntity.ok(

                    new ApiResponse<>(

                            true,

                            "Success",

                            service.findInstructorById(id)

                    )

            );

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)

                    .body(

                            new ApiResponse<>(

                                    false,

                                    e.getMessage(),

                                    null

                            )

                    );

        }

    }

    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> create(

            @RequestBody InstructorCreateRequest request) {

        Instructor instructor =

                service.createInstructor(request);

        return ResponseEntity.status(HttpStatus.CREATED)

                .body(

                        new ApiResponse<>(

                                true,

                                "Created",

                                instructor

                        )

                );

    }

}