package org.example.coursemanagement.services;

import org.example.coursemanagement.dto.CourseResponseV2;
import org.example.coursemanagement.dto.PageResponse;
import org.example.coursemanagement.enums.CourseStatus;
import org.example.coursemanagement.repositories.CourseRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class CourseService {

    private final CourseRepository courseRepository;


    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }


    public PageResponse<CourseResponseV2> getPagedCoursesByStatusV2(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction,
            CourseStatus status
    ) {


        // Tạo Pageable để gửi yêu cầu phân trang + sắp xếp xuống Repository
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(direction, sortBy)
        );


        // Repository trả trực tiếp DTO, không trả Entity Course
        Page<CourseResponseV2> courses =
                courseRepository.findAllCourseResponseByStatus(
                        status,
                        pageable
                );


        // Đóng gói Page thành PageResponse để trả API
        return new PageResponse<>(
                courses.getContent(),
                courses.getNumber(),
                courses.getSize(),
                courses.getTotalElements(),
                courses.getTotalPages()
        );
    }
}