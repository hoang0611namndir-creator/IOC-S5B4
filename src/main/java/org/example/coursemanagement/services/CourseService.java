package org.example.coursemanagement.services;


import org.example.coursemanagement.dto.CourseResponse;
import org.example.coursemanagement.dto.PageResponse;
import org.example.coursemanagement.enums.CourseStatus;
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



    public PageResponse<CourseResponse> getPagedCoursesByStatus(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction,
            CourseStatus status
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(direction, sortBy)
        );


        Page<Course> coursePage =
                courseRepository.findAllByStatus(status, pageable);


        Page<CourseResponse> responsePage =
                coursePage.map(course ->
                        new CourseResponse(
                                course.getId(),
                                course.getTitle(),
                                course.getDescription(),
                                course.getStatus()
                        )
                );


        return new PageResponse<>(responsePage);
    }
}