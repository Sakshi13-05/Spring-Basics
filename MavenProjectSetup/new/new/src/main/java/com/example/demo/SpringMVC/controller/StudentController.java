package com.example.demo.SpringMVC.controller;

import org.springframework.web.bind.annotation.RestController;
import java.util.*;

import com.example.demo.SpringMVC.dto.StudentDTO;
import com.example.demo.SpringMVC.entities.StudentEntity;
import com.example.demo.SpringMVC.repo.StudentRepository;
import com.example.demo.SpringMVC.service.StudentService;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/student")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/{studentId}")
    public StudentDTO getStudentById(@PathVariable Long studentId) {
        return studentService.getStudentById(studentId);
    }

    @GetMapping
    public List<StudentDTO> getAllStudents() {
        return studentService.getAllStudents();
    }

    @PostMapping("/create")
    public String createStudent(@RequestBody StudentDTO student) {
        return studentService.createStudent(student);
    }

    @PutMapping("/{studentId}")
    public StudentDTO updateStudent(@PathVariable Long studentId, @RequestBody StudentDTO updateDTO) {
        return studentService.updateStudent(studentId, updateDTO);
    }

    @PatchMapping("/{studentId}")
    public StudentDTO patchStudentDetails(@PathVariable Long studentId, @RequestBody Map<String, Object> details) {
        return studentService.patchStudentDetails(studentId, details);
    }

    @DeleteMapping("/{studentId}")
    public boolean deleteStudent(@PathVariable Long studentId) {
        return studentService.deleteStudent(studentId);
    }

}
