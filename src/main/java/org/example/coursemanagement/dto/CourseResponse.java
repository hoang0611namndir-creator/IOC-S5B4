package org.example.coursemanagement.dto;


public class CourseResponse {


    private Long id;

    private String title;

    private String description;

    private Integer credits;



    public CourseResponse(
            Long id,
            String title,
            String description,
            Integer credits
    ){
        this.id = id;
        this.title = title;
        this.description = description;
        this.credits = credits;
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