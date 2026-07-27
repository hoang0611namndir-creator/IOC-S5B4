package org.example.coursemanagement.models;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private Integer credits;


    @ManyToOne
    @JoinColumn(name = "instructor_id")
    private Instructor instructor;


    public Course() {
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


    public Instructor getInstructor() {
        return instructor;
    }


    public void setTitle(String title) {
        this.title = title;
    }


    public void setDescription(String description) {
        this.description = description;
    }


    public void setCredits(Integer credits) {
        this.credits = credits;
    }


    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }
}