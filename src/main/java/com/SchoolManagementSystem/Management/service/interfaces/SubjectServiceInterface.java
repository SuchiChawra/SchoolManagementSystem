package com.SchoolManagementSystem.Management.service.interfaces;

import com.SchoolManagementSystem.Management.beans.SubjectBean;
import org.hibernate.service.spi.ServiceException;

import java.util.List;

public interface SubjectServiceInterface {
    SubjectBean create(SubjectBean bean) throws ServiceException;
    SubjectBean update(Long id, SubjectBean bean) throws ServiceException;
    boolean delete(Long id) throws ServiceException;
    List<SubjectBean> findAll() throws ServiceException;
    SubjectBean findById(Long id) throws ServiceException;
    boolean existsByClassAndName(Long classId, String subjectName) throws ServiceException;
}