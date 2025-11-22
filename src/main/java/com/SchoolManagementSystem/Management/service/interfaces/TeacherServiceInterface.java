package com.SchoolManagementSystem.Management.service.interfaces;


import com.SchoolManagementSystem.Management.beans.TeacherBean;
import org.hibernate.service.spi.ServiceException;

import java.util.List;

public interface TeacherServiceInterface {
    TeacherBean create(TeacherBean bean) throws ServiceException;
    TeacherBean update(Long id, TeacherBean bean) throws ServiceException;
    boolean delete(Long id) throws ServiceException;
    List<TeacherBean> findAll() throws ServiceException;
    TeacherBean findById(Long id) throws ServiceException;
    boolean existsByEmail(String email) throws ServiceException;
    boolean existsByPhone(String phone) throws ServiceException;
}
