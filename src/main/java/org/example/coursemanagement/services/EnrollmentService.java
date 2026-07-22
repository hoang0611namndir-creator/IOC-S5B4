package org.example.coursemanagement.services;

import org.example.coursemanagement.models.Course;
import org.example.coursemanagement.models.Student;
import org.example.coursemanagement.models.StudentEnrollment;
import org.example.coursemanagement.repositories.CourseRepository;
import org.example.coursemanagement.repositories.StudentEnrollmentRepository;
import org.example.coursemanagement.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class EnrollmentService {

    private final StudentRepository studentRepository;

    private final CourseRepository courseRepository;

    private final StudentEnrollmentRepository enrollmentRepository;

    @Autowired
    public EnrollmentService(StudentRepository studentRepository, CourseRepository courseRepository, StudentEnrollmentRepository enrollmentRepository){
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public List<StudentEnrollment> getAllStudents(){
        return enrollmentRepository.findAll();
    }
    public void enrollStudent(Long studentId,
                              Long courseId){

        Student student =
                studentRepository.findById(studentId)
                        .orElseThrow(() ->
                                new RuntimeException("Student not found"));

        Course course =
                courseRepository.findById(courseId)
                        .orElseThrow(() ->
                                new RuntimeException("Course not found"));

        StudentEnrollment enrollment =
                new StudentEnrollment();

        enrollment.setStudent(student);

        enrollment.setCourse(course);

        enrollmentRepository.save(enrollment);

    }
}
