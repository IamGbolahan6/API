package com.student_mss.management.controller;

import com.student_mss.management.model.Student;
import com.student_mss.management.service.studentservice;
import com.student_mss.management.service.studentservice;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final studentservice service;

    public StudentController(studentservice service) {
        this.service = service;
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudent();
    }
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return service.addStudent(student);
    }
}