package com.SchoolManagementSystem.Management.repository;

import com.SchoolManagementSystem.Management.model.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
    boolean existsBySchoolClass_IdAndSubjectName(Long classId, String subjectName);
}