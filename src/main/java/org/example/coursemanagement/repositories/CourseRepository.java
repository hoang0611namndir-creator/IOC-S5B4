package org.example.coursemanagement.repositories;


import org.example.coursemanagement.models.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface CourseRepository
        extends JpaRepository<Course, Long> {


}