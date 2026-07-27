package org.example.coursemanagement.repositories;


import org.example.coursemanagement.dto.CourseResponseV2;
import org.example.coursemanagement.enums.CourseStatus;
import org.example.coursemanagement.models.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {


    @Query("""
SELECT new com.example.coursemanagement.dto.CourseResponseV2(
    c.id,
    c.title,
    c.status
)
FROM Course c
WHERE c.status = :status
""")
    Page<CourseResponseV2> findAllCourseResponseByStatus(
            @Param("status") CourseStatus status,
            Pageable pageable
    );}