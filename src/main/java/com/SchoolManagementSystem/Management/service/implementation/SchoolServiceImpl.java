package com.SchoolManagementSystem.Management.service.implementation;


import com.SchoolManagementSystem.Management.beans.SchoolBean;
import com.SchoolManagementSystem.Management.model.School;
import com.SchoolManagementSystem.Management.repository.SchoolRepository;
import com.SchoolManagementSystem.Management.service.interfaces.SchoolServiceInterface;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SchoolServiceImpl implements SchoolServiceInterface {

    private final SchoolRepository repo;

    public SchoolServiceImpl(SchoolRepository repo) {
        this.repo = repo;
    }

    private SchoolBean toBean(School s) {
        if (s == null) return null;
        SchoolBean b = new SchoolBean();
        b.setId(s.getId());
        b.setName(s.getName());
        b.setAddress(s.getAddress());
        b.setContactNumber(s.getContactNumber());
        return b;
    }

    private School toEntity(SchoolBean b) {
        if (b == null) return null;
        School s = new School();
        s.setName(b.getName());
        s.setAddress(b.getAddress());
        s.setContactNumber(b.getContactNumber());
        return s;
    }

    @Override
    public SchoolBean create(SchoolBean bean) throws ServiceException {

        if (repo.existsByName(bean.getName())) {
            throw new ServiceException("School with same name already exists.");
        }
        if (bean.getContactNumber() != null && repo.existsByContactNumber(bean.getContactNumber())) {
            throw new ServiceException("Contact number already used by another school.");
        }

        School saved = repo.save(toEntity(bean));
        return toBean(saved);
    }

    @Override
    public SchoolBean update(Long id, SchoolBean bean) throws ServiceException {
        School existing = repo.findById(id).orElseThrow(() -> new ServiceException("School not found."));
        // if name changed, ensure uniqueness
        if (!existing.getName().equals(bean.getName()) && repo.existsByName(bean.getName())) {
            throw new ServiceException("Another school already uses that name.");
        }
        if (bean.getContactNumber() != null &&
                !bean.getContactNumber().equals(existing.getContactNumber()) &&
                repo.existsByContactNumber(bean.getContactNumber())) {
            throw new ServiceException("Contact number already used by another school.");
        }

        existing.setName(bean.getName());
        existing.setAddress(bean.getAddress());
        existing.setContactNumber(bean.getContactNumber());

        School saved = repo.save(existing);
        return toBean(saved);
    }

    @Override
    public boolean delete(Long id) throws ServiceException {
        if (!repo.existsById(id)) throw new ServiceException("School not found.");
        repo.deleteById(id);
        return true;
    }

    @Override
    public List<SchoolBean> findAll() throws ServiceException {
        return repo.findAll().stream().map(this::toBean).collect(Collectors.toList());
    }

    @Override
    public SchoolBean findById(Long id) throws ServiceException {
        return repo.findById(id).map(this::toBean).orElse(null);
    }

    @Override
    public boolean existsByContactNumber(String contactNumber) throws ServiceException {
        return repo.existsByContactNumber(contactNumber);
    }
}