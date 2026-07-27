package org.example.coursemanagement.controllers;

import org.example.coursemanagement.dto.ApiResponse;
import org.example.coursemanagement.dto.CourseResponseV2;
import org.example.coursemanagement.dto.PageResponse;
import org.example.coursemanagement.enums.CourseStatus;
import org.example.coursemanagement.services.CourseService;

import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/courses")
public class CourseController {


    private final CourseService courseService;


    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }


    @GetMapping("/v2")
    public ApiResponse<PageResponse<CourseResponseV2>> getCoursesV2(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size,

            @RequestParam(defaultValue = "title")
            String sortBy,

            @RequestParam(defaultValue = "ASC")
            Sort.Direction direction,

            @RequestParam(defaultValue = "ACTIVE")
            CourseStatus status

    ) {


        PageResponse<CourseResponseV2> courses =
                courseService.getPagedCoursesByStatusV2(
                        page,
                        size,
                        sortBy,
                        direction,
                        status
                );


        return new ApiResponse<>(
                true,
                "Get courses successfully",
                courses
        );
    }
}