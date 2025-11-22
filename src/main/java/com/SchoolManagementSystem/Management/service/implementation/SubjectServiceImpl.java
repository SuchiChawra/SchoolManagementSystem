package com.SchoolManagementSystem.Management.service.implementation;

import com.SchoolManagementSystem.Management.beans.SubjectBean;
import com.SchoolManagementSystem.Management.exception.ServiceException;
import com.SchoolManagementSystem.Management.model.Classes;
import com.SchoolManagementSystem.Management.model.Subject;
import com.SchoolManagementSystem.Management.repository.ClassRepository;
import com.SchoolManagementSystem.Management.repository.SubjectRepository;
import com.SchoolManagementSystem.Management.service.interfaces.SubjectServiceInterface;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SubjectServiceImpl implements SubjectServiceInterface {

    private final SubjectRepository repo;
    private final ClassRepository classesRepo;

    public SubjectServiceImpl(SubjectRepository repo, ClassRepository classesRepo) {
        this.repo = repo;
        this.classesRepo = classesRepo;
    }

    private SubjectBean toBean(Subject s) {
        if (s == null) return null;
        SubjectBean b = new SubjectBean();
        b.setId(s.getId());
        b.setClassId(s.getSchoolClass() != null ? s.getSchoolClass().getId() : null);
        b.setSubjectName(s.getSubjectName());
        return b;
    }

    private Subject toEntity(SubjectBean b) {
        if (b == null) return null;
        Subject s = new Subject();
        s.setSubjectName(b.getSubjectName());
        return s;
    }

    @Override
    public SubjectBean create(SubjectBean bean) {
        // validate class exists
        Classes cls = classesRepo.findById(bean.getClassId())
                .orElseThrow(() -> new ServiceException("Class not found with id: " + bean.getClassId()));

        // uniqueness check
        if (repo.existsBySchoolClass_IdAndSubjectName(bean.getClassId(), bean.getSubjectName())) {
            throw new ServiceException("Subject with same name already exists for this class.");
        }

        Subject s = toEntity(bean);
        s.setSchoolClass(cls);
        Subject saved = repo.save(s);
        return toBean(saved);
    }

    @Override
    public SubjectBean update(Long id, SubjectBean bean) {
        Subject existing = repo.findById(id).orElseThrow(() -> new ServiceException("Subject not found"));

        // if class or name changed, checking  uniqueness
        Long newClassId = bean.getClassId();
        String newName = bean.getSubjectName();

        if (newClassId == null) throw new ServiceException("classId required");

        if (!existing.getSubjectName().equals(newName) || !existing.getSchoolClass().getId().equals(newClassId)) {
            if (repo.existsBySchoolClass_IdAndSubjectName(newClassId, newName)) {
                throw new ServiceException("Subject with same name already exists for this class.");
            }
        }

        Classes cls = classesRepo.findById(newClassId)
                .orElseThrow(() -> new ServiceException("Class not found with id: " + newClassId));

        existing.setSubjectName(newName);
        existing.setSchoolClass(cls);

        Subject saved = repo.save(existing);
        return toBean(saved);
    }

    @Override
    public boolean delete(Long id) {
        if (!repo.existsById(id)) throw new ServiceException("Subject not found");
        repo.deleteById(id);
        return true;
    }

    @Override
    public List<SubjectBean> findAll() {
        return repo.findAll().stream().map(this::toBean).collect(Collectors.toList());
    }

    @Override
    public SubjectBean findById(Long id) {
        return repo.findById(id).map(this::toBean).orElse(null);
    }

    @Override
    public boolean existsByClassAndName(Long classId, String subjectName) {
        return repo.existsBySchoolClass_IdAndSubjectName(classId, subjectName);
    }
}