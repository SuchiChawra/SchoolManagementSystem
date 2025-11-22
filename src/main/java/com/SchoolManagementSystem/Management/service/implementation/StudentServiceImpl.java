package com.SchoolManagementSystem.Management.service.implementation;

import com.SchoolManagementSystem.Management.beans.StudentBean;
import com.SchoolManagementSystem.Management.enums.Gender;
import com.SchoolManagementSystem.Management.exception.ServiceException;
import com.SchoolManagementSystem.Management.model.*;
import com.SchoolManagementSystem.Management.repository.*;
import com.SchoolManagementSystem.Management.service.interfaces.StudentServiceInterface;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentServiceInterface {

    private final StudentRepository studentRepo;
    private final SchoolRepository schoolRepo;
    private final TeacherRepository teacherRepo;
    private final ClassRepository classesRepo;

    public StudentServiceImpl(StudentRepository studentRepo,
                              SchoolRepository schoolRepo,
                              TeacherRepository teacherRepo,
                              ClassRepository classesRepo) {

        this.studentRepo = studentRepo;
        this.schoolRepo = schoolRepo;
        this.teacherRepo = teacherRepo;
        this.classesRepo = classesRepo;
    }

    // Convert Entity → Bean
    private StudentBean toBean(Student s) {
        if (s == null) return null;

        StudentBean b = new StudentBean();
        b.setId(s.getId());
        b.setSchoolId(s.getSchool() != null ? s.getSchool().getId() : null);
        b.setClassId(s.getSchoolClass() != null ? s.getSchoolClass().getId() : null);
        b.setTeacherId(s.getTeacher() != null ? s.getTeacher().getId() : null);
        b.setRollNumber(s.getRollNumber());
        b.setFirstName(s.getFirstName());
        b.setLastName(s.getLastName());
        b.setEmail(s.getEmail());
        b.setGender(s.getGender() != null ? s.getGender().name() : null);

        return b;
    }

    // Convert Bean → Entity (basic fields)
    private Student toEntity(StudentBean b) {
        if (b == null) return null;

        Student s = new Student();
        s.setFirstName(b.getFirstName());
        s.setLastName(b.getLastName());
        s.setEmail(b.getEmail());
        s.setRollNumber(b.getRollNumber());

        if (b.getGender() != null) {
            s.setGender(Gender.valueOf(b.getGender()));
        }

        return s;
    }

    // CREATE
    @Override
    public StudentBean create(StudentBean bean) {

        if (bean.getSchoolId() == null)
            throw new ServiceException("schoolId is required");

        if (bean.getEmail() != null && studentRepo.existsByEmail(bean.getEmail()))
            throw new ServiceException("Email already used");

        if (bean.getClassId() != null && bean.getRollNumber() != null) {
            boolean exists = studentRepo.existsByRollNumberAndSchoolClass_Id(
                    bean.getRollNumber(), bean.getClassId()
            );

            if (exists)
                throw new ServiceException("Roll number already exists in this class");
        }

        School school = schoolRepo.findById(bean.getSchoolId())
                .orElseThrow(() -> new ServiceException("School not found"));

        Student s = toEntity(bean);
        s.setSchool(school);

        if (bean.getClassId() != null) {
            Classes cls = classesRepo.findById(bean.getClassId())
                    .orElseThrow(() -> new ServiceException("Class not found"));
            s.setSchoolClass(cls);
        }

        if (bean.getTeacherId() != null) {
            Teacher t = teacherRepo.findById(bean.getTeacherId())
                    .orElseThrow(() -> new ServiceException("Teacher not found"));
            s.setTeacher(t);
        }

        Student saved = studentRepo.save(s);
        return toBean(saved);
    }

    // UPDATE
    @Override
    public StudentBean update(Long id, StudentBean bean) {

        Student existing = studentRepo.findById(id)
                .orElseThrow(() -> new ServiceException("Student not found"));

        if (bean.getEmail() != null &&
                !bean.getEmail().equals(existing.getEmail()) &&
                studentRepo.existsByEmail(bean.getEmail()))
            throw new ServiceException("Email already used");

        if (bean.getClassId() != null && bean.getRollNumber() != null) {
            boolean exists = studentRepo.existsByRollNumberAndSchoolClass_Id(
                    bean.getRollNumber(), bean.getClassId()
            );

            if (exists && !bean.getRollNumber().equals(existing.getRollNumber()))
                throw new ServiceException("Roll number already exists in this class");
        }

        existing.setFirstName(bean.getFirstName());
        existing.setLastName(bean.getLastName());
        existing.setEmail(bean.getEmail());
        existing.setRollNumber(bean.getRollNumber());

        if (bean.getGender() != null)
            existing.setGender(Gender.valueOf(bean.getGender()));

        if (bean.getClassId() != null) {
            Classes cls = classesRepo.findById(bean.getClassId())
                    .orElseThrow(() -> new ServiceException("Class not found"));
            existing.setSchoolClass(cls);
        }

        if (bean.getTeacherId() != null) {
            Teacher t = teacherRepo.findById(bean.getTeacherId())
                    .orElseThrow(() -> new ServiceException("Teacher not found"));
            existing.setTeacher(t);
        }

        Student saved = studentRepo.save(existing);
        return toBean(saved);
    }

    // DELETE
    @Override
    public boolean delete(Long id) {
        if (!studentRepo.existsById(id))
            throw new ServiceException("Student not found");

        studentRepo.deleteById(id);
        return true;
    }

    // FIND ALL
    @Override
    public List<StudentBean> findAll() {
        return studentRepo.findAll().stream()
                .map(this::toBean)
                .collect(Collectors.toList());
    }

    // FIND BY ID
    @Override
    public StudentBean findById(Long id) {
        return studentRepo.findById(id)
                .map(this::toBean)
                .orElse(null);
    }
}