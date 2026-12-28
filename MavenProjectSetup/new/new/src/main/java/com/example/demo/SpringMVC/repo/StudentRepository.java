package com.example.demo.SpringMVC.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.SpringMVC.entities.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity, Long> {

}
