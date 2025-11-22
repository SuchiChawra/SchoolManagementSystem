package com.SchoolManagementSystem.Management.model;
import jakarta.persistence.*;

@Entity
@Table(name = "classes_details",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"class_name", "section", "school_id"})
        })
public class Classes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many classes  to one school
    @ManyToOne
    @JoinColumn(name = "school_id", nullable = false)
    private School school;

    @Column(name = "class_name", length = 50, nullable = false)
    private String className;

    @Column(length = 1, nullable = false)
    private String section;

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public School getSchool() { return school; }
    public void setSchool(School school) { this.school = school; }

    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }

    public String getSection() { return section; }
    public void setSection(String section) { this.section = section; }
}
