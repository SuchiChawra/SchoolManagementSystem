package com.SchoolManagementSystem.Management.repository;

import com.SchoolManagementSystem.Management.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
    boolean existsByEmail(String email);
    boolean existsByRollNumberAndSchoolClass_Id(Integer rollNumber, Long classId);
}