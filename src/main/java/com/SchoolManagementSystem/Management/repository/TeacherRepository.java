package com.SchoolManagementSystem.Management.repository;

import com.SchoolManagementSystem.Management.model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);
}
