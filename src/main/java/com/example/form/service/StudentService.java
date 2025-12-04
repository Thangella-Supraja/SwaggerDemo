package com.example.form.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.form.entity.Student;
import com.example.form.model.StudentRequest;

import com.example.form.repo.StudentRepository;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public Student saveStudent(StudentRequest request) {

        Student student = new Student();
        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setEmail(request.getEmail());
        student.setAge(request.getAge());
        student.setCourse(request.getCourse());

        return repository.save(student);
    }
    // ✅ GET all students
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // ✅ GET student by ID
    public Student getStudentById(Long id) {
        return repository.findById(id).orElse(null);
    }
}
