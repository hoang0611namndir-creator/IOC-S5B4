package org.example.coursemanagement.services;

import org.example.coursemanagement.dto.InstructorCreateRequest;
import org.example.coursemanagement.models.Instructor;
import org.example.coursemanagement.repositories.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService {

    private final InstructorRepository repository;

    @Autowired
    public InstructorService(InstructorRepository repository) {
        this.repository = repository;
    }

    //GET ALL

    public List<Instructor> findAllInstructors() {

        return repository.findAll();

    }

    //GET BY ID

    public Instructor findInstructorById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Instructor not found"));

    }

    //CREATE

    public Instructor createInstructor(InstructorCreateRequest req) {

        Instructor instructor = new Instructor();

        instructor.setName(req.getName());

        instructor.setEmail(req.getEmail());

        return repository.save(instructor);

    }

}