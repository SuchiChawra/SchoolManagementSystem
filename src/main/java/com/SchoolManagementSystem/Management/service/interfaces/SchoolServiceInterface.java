
package com.SchoolManagementSystem.Management.service.interfaces;


import com.SchoolManagementSystem.Management.beans.SchoolBean;
import org.hibernate.service.spi.ServiceException;

import java.util.List;

public interface SchoolServiceInterface {
    SchoolBean create(SchoolBean school) throws ServiceException;

    SchoolBean update(Long id, SchoolBean school) throws ServiceException;

    boolean delete(Long id) throws ServiceException;

    List<SchoolBean> findAll() throws ServiceException;

    SchoolBean findById(Long id) throws ServiceException;

    boolean existsByContactNumber(String contactNumber) throws ServiceException;
}