package com.SchoolManagementSystem.Management.beans;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class SubjectBean {
    private Long id;

    @NotNull(message = "classId required")
    private Long classId;

    @NotBlank(message = "subjectName required")
    @Size(max = 100, message = "subjectName max 100 chars")
    private String subjectName;

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getClassId() { return classId; }
    public void setClassId(Long classId) { this.classId = classId; }

    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }
}