package com.SchoolManagementSystem.Management.service.interfaces;

import com.SchoolManagementSystem.Management.beans.StudentBean;
import org.hibernate.service.spi.ServiceException;


import java.util.List;

public interface StudentServiceInterface {
    StudentBean create(StudentBean bean) throws ServiceException;
    StudentBean update(Long id, StudentBean bean) throws ServiceException;
    boolean delete(Long id) throws ServiceException;
    List<StudentBean> findAll() throws ServiceException;
    StudentBean findById(Long id) throws ServiceException;
}