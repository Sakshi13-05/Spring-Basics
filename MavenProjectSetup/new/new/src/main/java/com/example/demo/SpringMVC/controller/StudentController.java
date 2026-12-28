package com.example.demo.SpringMVC.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.SpringMVC.dto.StudentDTO;
import com.example.demo.SpringMVC.entities.StudentEntity;
import com.example.demo.SpringMVC.repo.StudentRepository;

import ch.qos.logback.core.net.ssl.SSLNestedComponentRegistryRules;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class StudentController {

    private StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/student/{studentId}")
    public StudentEntity getStudentById(@PathVariable Long studentId) {
        return studentRepository.findById(studentId).orElse(null);
    }

    @GetMapping("student")
    public String getStudentEmail(
            @RequestParam Long studentId,
            @RequestParam String studentName) {
        StudentDTO obj = new StudentDTO(studentId, studentName, "s@gmail.com", 13, LocalDate.of(2005, 5, 12), true);
        return "Student email id is: " + obj.getEmail();
    }

    @PostMapping("/student/create")
    public String createStudent(@RequestBody StudentDTO student) {
        StudentEntity entity = new StudentEntity(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getAge(),
                student.getDateOfJoining(),
                student.isActive());

        studentRepository.save(entity);
        return "created";
    }
}
