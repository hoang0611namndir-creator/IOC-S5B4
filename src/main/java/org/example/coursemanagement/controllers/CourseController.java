package org.example.coursemanagement.controllers;


import org.example.coursemanagement.dto.ApiResponse;
import org.example.coursemanagement.dto.CourseResponse;
import org.example.coursemanagement.services.CourseService;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/courses")
public class CourseController {



    private final CourseService courseService;



    public CourseController(
            CourseService courseService
    ){
        this.courseService = courseService;
    }




    @GetMapping
    public ResponseEntity<ApiResponse<Page<CourseResponse>>> getCourses(


            @RequestParam(defaultValue = "0")
            int page,


            @RequestParam(defaultValue = "10")
            int size,


            @RequestParam(required = false)
            String sortBy,


            @RequestParam(defaultValue = "DESC")
            Sort.Direction direction

    ){


        Page<CourseResponse> result =
                courseService.getPagedCourses(
                        page,
                        size,
                        sortBy,
                        direction
                );



        return ResponseEntity.ok(
                ApiResponse.success(result)
        );
    }

}