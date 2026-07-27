package org.example.coursemanagement.controllers;


import org.example.coursemanagement.dto.ApiResponse;
import org.example.coursemanagement.dto.CourseResponse;
import org.example.coursemanagement.dto.PageResponse;
import org.example.coursemanagement.models.Course;
import org.example.coursemanagement.repositories.CourseRepository;
import org.example.coursemanagement.services.CourseService;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/courses")

public class CourseController {

    private final CourseRepository courseRepository;


    private final CourseService courseService;



    public CourseController(
            CourseRepository courseRepository, CourseService courseService
    ){
        this.courseRepository = courseRepository;
        this.courseService = courseService;
    }




    @GetMapping
    public PageResponse<CourseResponse> getPagedCourses(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction
    ){

        if(page < 0){
            page = 0;
        }


        if(sortBy == null || sortBy.isBlank()){
            sortBy = "id";
        }


        Sort sort = Sort.by(
                direction,
                sortBy
        );


        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        sort
                );


        Page<Course> coursePage =
                courseRepository.findAll(pageable);



        // Page<Course> -> Page<CourseResponse>
        Page<CourseResponse> responsePage =
                coursePage.map(
                        course -> new CourseResponse(
                                course.getId(),
                                course.getTitle(),
                                course.getDescription(),
                                course.getStatus()
                        )
                );



        return new PageResponse<>(
                responsePage.getContent(),
                responsePage.getNumber(),
                responsePage.getSize(),
                (int) responsePage.getTotalElements(),
                responsePage.getTotalPages(),
                responsePage.isLast()
        );
    }
}