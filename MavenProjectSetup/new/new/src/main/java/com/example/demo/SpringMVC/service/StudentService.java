package com.example.demo.SpringMVC.service;

import org.modelmapper.ModelMapper;
import org.springframework.data.util.ReflectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.demo.SpringMVC.dto.StudentDTO;
import com.example.demo.SpringMVC.entities.StudentEntity;
import com.example.demo.SpringMVC.repo.StudentRepository;

import jakarta.persistence.EntityNotFoundException;

import java.lang.reflect.Field;
import java.util.*;
import java.util.stream.*;;

@Service
public class StudentService {
    private StudentRepository studentRepository;
    private ModelMapper modelMapper;

    public StudentService(StudentRepository studentRepository, ModelMapper modelMapper) {
        this.studentRepository = studentRepository;
        this.modelMapper = modelMapper;
    }

    public StudentDTO getStudentById(Long studentId) {
        StudentEntity entity = studentRepository.findById(studentId).orElse(null);
        return modelMapper.map(entity, StudentDTO.class);
    }

    public List<StudentDTO> getAllStudents() {
        List<StudentEntity> listOfStudent = studentRepository.findAll();

        return listOfStudent.stream()
                .map(student -> modelMapper.map(student, StudentDTO.class))
                .toList();
    }

    public String createStudent(@RequestBody StudentDTO student) {
        StudentEntity entity = new StudentEntity(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getAge(),
                student.getDateOfJoining(),
                student.isActive());

        studentRepository.save(entity);
        return "New Record Created";
    }

    public StudentDTO updateStudent(@PathVariable Long studentId, @RequestBody StudentDTO updateDTO) {
        if (!validate(studentId)) {
            return null;
        }

        StudentEntity requestedChange = modelMapper.map(updateDTO, StudentEntity.class);
        requestedChange.setId(studentId);

        StudentEntity updatedRecord = studentRepository.save(requestedChange);
        return modelMapper.map(updatedRecord, StudentDTO.class);

    }

    public StudentDTO patchStudentDetails(@PathVariable Long studentId, @RequestBody Map<String, Object> details) {
        if (!validate(studentId)) {
            return null;
        }

        StudentEntity existingRecord = studentRepository.findById(studentId).get();
        details.forEach((key, value) -> {
            Field fieldToUpdate = ReflectionUtils.findRequiredField(StudentEntity.class, key);

            if (fieldToUpdate == null) {
                return;
            }

            fieldToUpdate.setAccessible(true);
            ReflectionUtils.setField(fieldToUpdate, existingRecord, value);
        });

        studentRepository.save(existingRecord);

        return modelMapper.map(existingRecord, StudentDTO.class);
    }

    public boolean deleteStudent(@PathVariable Long studentId) {

        if (!validate(studentId)) {
            return false;
        }

        studentRepository.deleteById(studentId);
        return true;
    }

    private boolean validate(Long studentId) {
        return studentRepository.existsById(studentId);
    }
}
