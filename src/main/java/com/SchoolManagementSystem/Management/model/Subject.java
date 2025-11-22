package com.SchoolManagementSystem.Management.model;

import jakarta.persistence.*;

@Entity
@Table(name = "subjects_details",
        uniqueConstraints = @UniqueConstraint(columnNames = {"class_id", "subject_name"}))
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many subjects belong to one class
    @ManyToOne
    @JoinColumn(name = "class_id", nullable = false)
    private Classes schoolClass;

    @Column(name = "subject_name", length = 100, nullable = false)
    private String subjectName;

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Classes getSchoolClass() { return schoolClass; }
    public void setSchoolClass(Classes schoolClass) { this.schoolClass = schoolClass; }

    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }
}