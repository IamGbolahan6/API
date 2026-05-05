package com.student_mss.management.service;
import com.student_mss.management.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class studentservice {

    private List<Student> students = new ArrayList<>();
    private Long idCounter = 1L;

    public Student addStudent(Student student) {
        student.setId(idCounter++);
        students.add(student);
        return student;
    }

    public List<Student> getAllStudent() {
        return students;
    }
}