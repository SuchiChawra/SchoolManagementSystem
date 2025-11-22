package com.SchoolManagementSystem.Management.service.implementation;

import com.SchoolManagementSystem.Management.beans.ClassBean;
import com.SchoolManagementSystem.Management.exception.ServiceException;
import com.SchoolManagementSystem.Management.model.Classes;
import com.SchoolManagementSystem.Management.model.School;
import com.SchoolManagementSystem.Management.repository.ClassRepository;
import com.SchoolManagementSystem.Management.repository.SchoolRepository;

import com.SchoolManagementSystem.Management.service.interfaces.ClassServiceInterface;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClassServiceImpl implements ClassServiceInterface {

    private final ClassRepository classRepo;
    private final SchoolRepository schoolRepo;

    public ClassServiceImpl(ClassRepository classRepo, SchoolRepository schoolRepo) {
        this.classRepo = classRepo;
        this.schoolRepo = schoolRepo;
    }

    private ClassBean toBean(Classes c) {
        ClassBean b = new ClassBean();
        b.setId(c.getId());
        b.setSchoolId(c.getSchool().getId());
        b.setClassName(c.getClassName());
        b.setSection(c.getSection());
        return b;
    }

    private Classes toEntity(ClassBean b) {
        Classes c = new Classes();
        c.setClassName(b.getClassName());
        c.setSection(b.getSection());
        return c;
    }

    @Override
    public ClassBean create(ClassBean bean) {

        School school = schoolRepo.findById(bean.getSchoolId())
                .orElseThrow(() -> new ServiceException("Invalid schoolId"));

        // uniqueness check
        if (classRepo.existsByClassNameAndSectionAndSchool_Id(
                bean.getClassName(), bean.getSection(), bean.getSchoolId())) {
            throw new ServiceException("Class already exists for this school");
        }

        Classes c = toEntity(bean);
        c.setSchool(school);

        return toBean(classRepo.save(c));
    }

    @Override
    public ClassBean update(Long id, ClassBean bean) {
        Classes existing = classRepo.findById(id)
                .orElseThrow(() -> new ServiceException("Class not found"));

        if (classRepo.existsByClassNameAndSectionAndSchool_Id(
                bean.getClassName(), bean.getSection(), bean.getSchoolId()
        ) && (!existing.getClassName().equals(bean.getClassName())
                || !existing.getSection().equals(bean.getSection()))) {
            throw new ServiceException("Duplicate class for this school");
        }

        existing.setClassName(bean.getClassName());
        existing.setSection(bean.getSection());

        return toBean(classRepo.save(existing));
    }

    @Override
    public boolean delete(Long id) {
        if (!classRepo.existsById(id)) throw new ServiceException("Class not found");
        classRepo.deleteById(id);
        return true;
    }

    @Override
    public ClassBean findById(Long id) {
        return classRepo.findById(id).map(this::toBean).orElse(null);
    }

    @Override
    public List<ClassBean> findAll() {
        return classRepo.findAll().stream().map(this::toBean).collect(Collectors.toList());
    }
}
