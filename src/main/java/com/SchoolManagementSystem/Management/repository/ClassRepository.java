package com.SchoolManagementSystem.Management.repository;

import com.SchoolManagementSystem.Management.model.Classes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClassRepository extends JpaRepository<Classes, Long> {

    boolean existsByClassNameAndSectionAndSchool_Id(String className, String section, Long schoolId);
}
