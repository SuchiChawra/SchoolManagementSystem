package com.SchoolManagementSystem.Management.repository;

import com.SchoolManagementSystem.Management.model.School;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SchoolRepository extends JpaRepository<School, Long> {
        boolean existsByName(String name);
        boolean existsByContactNumber(String contactNumber);
}
