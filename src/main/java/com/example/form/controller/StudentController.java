package com.example.form.controller;



import com.example.form.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.form.model.StudentRequest;
import com.example.form.service.StudentService;


import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping("/register")
    public String register(@RequestBody StudentRequest request) {
        service.saveStudent(request);
        return "Student Registered Successfully!";
    }
    // ✅ GET - Fetch all students
    @GetMapping("/all")
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }
    // ✅ GET - Fetch student by ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return service.getStudentById(id);
    }
}
