package org.example.coursemanagement.models;


import jakarta.persistence.*;
import java.util.List;


@Entity
@Table(name = "instructors")
public class Instructor {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String name;



    @OneToMany(mappedBy = "instructor")
    private List<Course> courses;



    public Instructor() {
    }



    public Long getId() {
        return id;
    }


    public String getName() {
        return name;
    }


    public List<Course> getCourses() {
        return courses;
    }
}