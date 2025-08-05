package com.example.studentMangSystem.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.studentMangSystem.Entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
