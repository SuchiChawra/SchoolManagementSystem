package com.SchoolManagementSystem.Management.service.implementation;

import com.SchoolManagementSystem.Management.beans.TeacherBean;
import com.SchoolManagementSystem.Management.exception.ServiceException;
import com.SchoolManagementSystem.Management.model.School;
import com.SchoolManagementSystem.Management.model.Teacher;
import com.SchoolManagementSystem.Management.repository.SchoolRepository;
import com.SchoolManagementSystem.Management.repository.TeacherRepository;
import com.SchoolManagementSystem.Management.service.interfaces.TeacherServiceInterface;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TeacherServiceImpl implements TeacherServiceInterface {

    private final TeacherRepository teacherRepo;
    private final SchoolRepository schoolRepo;

    public TeacherServiceImpl(TeacherRepository teacherRepo, SchoolRepository schoolRepo) {
        this.teacherRepo = teacherRepo;
        this.schoolRepo = schoolRepo;
    }

    private TeacherBean toBean(Teacher t) {
        TeacherBean b = new TeacherBean();
        b.setId(t.getId());
        b.setSchoolId(t.getSchool().getId());
        b.setFirstName(t.getFirstName());
        b.setLastName(t.getLastName());
        b.setEmail(t.getEmail());
        b.setPhone(t.getPhone());
        b.setSubject(t.getSubject());
        return b;
    }

    private Teacher toEntity(TeacherBean b) {
        Teacher t = new Teacher();
        t.setFirstName(b.getFirstName());
        t.setLastName(b.getLastName());
        t.setEmail(b.getEmail());
        t.setPhone(b.getPhone());
        t.setSubject(b.getSubject());

        School s = schoolRepo.findById(b.getSchoolId())
                .orElseThrow(() -> new ServiceException("School not found with id: " + b.getSchoolId()));
        t.setSchool(s);

        return t;
    }

    @Override
    public TeacherBean create(TeacherBean bean) {

        if (teacherRepo.existsByEmail(bean.getEmail())) {
            throw new ServiceException("Email already used by another teacher.");
        }

        if (bean.getPhone() != null && teacherRepo.existsByPhone(bean.getPhone())) {
            throw new ServiceException("Phone already used by another teacher.");
        }

        Teacher saved = teacherRepo.save(toEntity(bean));
        return toBean(saved);
    }

    @Override
    public TeacherBean update(Long id, TeacherBean bean) {

        Teacher existing = teacherRepo.findById(id)
                .orElseThrow(() -> new ServiceException("Teacher not found."));

        if (!existing.getEmail().equals(bean.getEmail())
                && teacherRepo.existsByEmail(bean.getEmail())) {
            throw new ServiceException("Email already used by another teacher.");
        }

        if (bean.getPhone() != null
                && !bean.getPhone().equals(existing.getPhone())
                && teacherRepo.existsByPhone(bean.getPhone())) {
            throw new ServiceException("Phone already used by another teacher.");
        }

        existing.setFirstName(bean.getFirstName());
        existing.setLastName(bean.getLastName());
        existing.setEmail(bean.getEmail());
        existing.setPhone(bean.getPhone());
        existing.setSubject(bean.getSubject());

        if (!bean.getSchoolId().equals(existing.getSchool().getId())) {
            School s = schoolRepo.findById(bean.getSchoolId())
                    .orElseThrow(() -> new ServiceException("School not found."));
            existing.setSchool(s);
        }

        Teacher saved = teacherRepo.save(existing);

        return toBean(saved);
    }

    @Override
    public boolean delete(Long id) {
        if (!teacherRepo.existsById(id)) {
            throw new ServiceException("Teacher not found.");
        }
        teacherRepo.deleteById(id);
        return true;
    }

    @Override
    public List<TeacherBean> findAll() {
        return teacherRepo.findAll().stream().map(this::toBean).collect(Collectors.toList());
    }

    @Override
    public TeacherBean findById(Long id) {
        return teacherRepo.findById(id).map(this::toBean).orElse(null);
    }

    @Override
    public boolean existsByEmail(String email) {
        return teacherRepo.existsByEmail(email);
    }

    @Override
    public boolean existsByPhone(String phone) {
        return teacherRepo.existsByPhone(phone);
    }
}