package com.SchoolManagementSystem.Management.service.interfaces;

import com.SchoolManagementSystem.Management.beans.AttendanceBean;
import org.hibernate.service.spi.ServiceException;

import java.time.LocalDate;
import java.util.List;

public interface AttendanceServiceInterface {
    AttendanceBean create(AttendanceBean bean) throws ServiceException;
    AttendanceBean update(Long id, AttendanceBean bean) throws ServiceException;
    boolean delete(Long id) throws ServiceException;
    AttendanceBean findById(Long id) throws ServiceException;
    List<AttendanceBean> findAll() throws ServiceException;
    List<AttendanceBean> findByDate(LocalDate date) throws ServiceException;
    List<AttendanceBean> findByStudentId(Long studentId) throws ServiceException;
    boolean existsForStudentOnDate(Long studentId, LocalDate date) throws ServiceException;
}