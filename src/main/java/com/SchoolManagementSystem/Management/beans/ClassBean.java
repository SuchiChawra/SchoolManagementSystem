package com.SchoolManagementSystem.Management.beans;

import jakarta.validation.constraints.*;

public class ClassBean {

    private Long id;

    @NotNull(message = "schoolId is required")
    private Long schoolId;

    @NotBlank(message = "className is required")
    @Size(max = 50, message = "className max 50 chars")
    private String className;

    @NotBlank(message = "section is required")
    @Size(max = 1, message = "section must be 1 character")
    private String section;

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getSchoolId() { return schoolId; }
    public void setSchoolId(Long schoolId) { this.schoolId = schoolId; }

    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }

    public String getSection() { return section; }
    public void setSection(String section) { this.section = section; }
}