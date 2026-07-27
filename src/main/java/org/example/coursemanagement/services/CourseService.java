package org.example.coursemanagement.services;


import org.example.coursemanagement.dto.CourseResponse;
import org.example.coursemanagement.dto.PageResponse;
import org.example.coursemanagement.models.Course;
import org.example.coursemanagement.repositories.CourseRepository;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;


@Service
public class CourseService {


    private final CourseRepository courseRepository;



    public CourseService(
            CourseRepository courseRepository
    ){
        this.courseRepository = courseRepository;
    }



    public PageResponse<CourseResponse> getPagedCourses(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction
    ){


        // safety check
        if(page < 0){
            page = 0;
        }



        // default sort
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



        Page<Course> courses =
                courseRepository.findAll(pageable);



        return courses.map(
                course -> new CourseResponse(
                        course.getId(),
                        course.getTitle(),
                        course.getDescription(),
                        course.getCredits()
                )
        );
    }
}