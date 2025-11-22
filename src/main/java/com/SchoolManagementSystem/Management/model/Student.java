package com.SchoolManagementSystem.Management.model;

import com.SchoolManagementSystem.Management.enums.Gender;
import jakarta.persistence.*;

@Entity
@Table(name = "students_details",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "email"),
                @UniqueConstraint(columnNames = {"roll_number", "class_id"})
        })
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // keep school relation (many students belong to one school)
    @ManyToOne
    @JoinColumn(name = "school_id", nullable = false)
    private School school;

    // class relation (many students belong to one class)
    @ManyToOne
    @JoinColumn(name = "class_id")
    private Classes schoolClass; // adjust name if your class entity differs

    // optional teacher relation if you want (many students may have a teacher)
    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;

    @Column(name = "roll_number")
    private Integer rollNumber;

    @Column(name = "first_name", length = 100, nullable = false)
    private String firstName;

    @Column(name = "last_name", length = 100)
    private String lastName;

    @Column(length = 100, unique = true)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(length = 10)
    private Gender gender;

    // getters & setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public School getSchool() { return school; }
    public void setSchool(School school) { this.school = school; }

    public Classes getSchoolClass() { return schoolClass; }
    public void setSchoolClass(Classes schoolClass) { this.schoolClass = schoolClass; }

    public Teacher getTeacher() { return teacher; }
    public void setTeacher(Teacher teacher) { this.teacher = teacher; }

    public Integer getRollNumber() { return rollNumber; }
    public void setRollNumber(Integer rollNumber) { this.rollNumber = rollNumber; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Gender getGender() { return gender; }
    public void setGender(Gender gender) { this.gender = gender; }

    // Gender enum nested or separate file (I show separate below)
}
