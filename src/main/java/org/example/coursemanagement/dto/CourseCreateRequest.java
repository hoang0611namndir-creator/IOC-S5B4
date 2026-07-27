package org.example.coursemanagement.dto;

public class CourseCreateRequest {

    private String title;

    private String description;

    private Integer credits;

    private Long instructorId;


    public CourseCreateRequest() {
    }


    public String getTitle() {
        return title;
    }


    public String getDescription() {
        return description;
    }


    public Integer getCredits() {
        return credits;
    }


    public Long getInstructorId() {
        return instructorId;
    }
}