package com.example.demo.SpringMVC.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.SpringMVC.dto.StudentDTO;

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
    @GetMapping("/rollnumber")
    public int getRollNumber() {
        return 456;
    }

    @GetMapping("/student/{studentId}")
    public StudentDTO getStudentById(@PathVariable Long studentId) {
        return new StudentDTO(studentId, "sakshi", "s@gmail.com", 13, LocalDate.of(2005, 5, 12), true);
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
        student.setId(1L);
        return "created";
    }
}
