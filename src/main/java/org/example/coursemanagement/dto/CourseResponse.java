package org.example.coursemanagement.dto;


import org.example.coursemanagement.enums.CourseStatus;

public class CourseResponse {


    private Long id;

    private String title;

    private String description;

    private CourseStatus status;



    public CourseResponse(
            Long id,
            String title,
            String description,
            CourseStatus status
    ){
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;

    }



    public Long getId() {
        return id;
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
}