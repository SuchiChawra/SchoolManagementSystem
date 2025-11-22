package com.SchoolManagementSystem.Management.service.interfaces;

import com.SchoolManagementSystem.Management.beans.ClassBean;
import org.hibernate.service.spi.ServiceException;

import java.util.List;

public interface ClassServiceInterface {

    ClassBean create(ClassBean bean) throws ServiceException;
    ClassBean update(Long id, ClassBean bean) throws ServiceException;
    boolean delete(Long id) throws ServiceException;
    ClassBean findById(Long id) throws ServiceException;
    List<ClassBean> findAll() throws ServiceException;
}