package com.SchoolManagementSystem.Management.repository;

import com.SchoolManagementSystem.Management.model.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    boolean existsByStudent_IdAndAttendanceDate(Long studentId, LocalDate date);
    Optional<Attendance> findByStudent_IdAndAttendanceDate(Long studentId, LocalDate date);
    List<Attendance> findByAttendanceDate(LocalDate date);
    List<Attendance> findByStudent_Id(Long studentId);
}