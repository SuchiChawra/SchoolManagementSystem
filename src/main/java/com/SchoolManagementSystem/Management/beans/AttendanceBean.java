package com.SchoolManagementSystem.Management.beans;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class AttendanceBean {

    private Long id;

    @NotNull(message = "studentId is required")
    private Long studentId;

    @NotNull(message = "attendanceDate is required (ISO yyyy-MM-dd)")
    private LocalDate attendanceDate;

    @NotNull(message = "status is required (PRESENT or ABSENT)")
    private String status; // use "PRESENT" or "ABSENT"

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public LocalDate getAttendanceDate() { return attendanceDate; }
    public void setAttendanceDate(LocalDate attendanceDate) { this.attendanceDate = attendanceDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}