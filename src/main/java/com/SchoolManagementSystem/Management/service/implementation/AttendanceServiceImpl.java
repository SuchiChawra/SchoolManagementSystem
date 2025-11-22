package com.SchoolManagementSystem.Management.service.implementation;

import com.SchoolManagementSystem.Management.beans.AttendanceBean;
import com.SchoolManagementSystem.Management.enums.AttendanceStatus;
import com.SchoolManagementSystem.Management.exception.ServiceException;
import com.SchoolManagementSystem.Management.model.*;
import com.SchoolManagementSystem.Management.repository.*;
import com.SchoolManagementSystem.Management.service.interfaces.AttendanceServiceInterface;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AttendanceServiceImpl implements AttendanceServiceInterface {

    private final AttendanceRepository attendanceRepo;
    private final StudentRepository studentRepo;

    public AttendanceServiceImpl(AttendanceRepository attendanceRepo, StudentRepository studentRepo) {
        this.attendanceRepo = attendanceRepo;
        this.studentRepo = studentRepo;
    }

    private AttendanceBean toBean(Attendance a) {
        if (a == null) return null;
        AttendanceBean b = new AttendanceBean();
        b.setId(a.getId());
        b.setStudentId(a.getStudent() != null ? a.getStudent().getId() : null);
        b.setAttendanceDate(a.getAttendanceDate());
        b.setStatus(a.getStatus().name());
        return b;
    }

    private Attendance toEntity(AttendanceBean b) {
        if (b == null) return null;
        Attendance a = new Attendance();
        a.setAttendanceDate(b.getAttendanceDate());
        try {
            a.setStatus(AttendanceStatus.valueOf(b.getStatus()));
        } catch (IllegalArgumentException ex) {
            throw new ServiceException("Invalid status. Allowed: PRESENT, ABSENT");
        }
        return a;
    }

    @Override
    public AttendanceBean create(AttendanceBean bean) {
        // validations
        if (bean.getStudentId() == null) throw new ServiceException("studentId is required");
        if (bean.getAttendanceDate() == null) throw new ServiceException("attendanceDate is required");


        Student student = studentRepo.findById(bean.getStudentId())
                .orElseThrow(() -> new ServiceException("Student not found with id: " + bean.getStudentId()));

        if (attendanceRepo.existsByStudent_IdAndAttendanceDate(bean.getStudentId(), bean.getAttendanceDate())) {
            throw new ServiceException("Attendance already recorded for this student on " + bean.getAttendanceDate());
        }

        Attendance a = toEntity(bean);
        a.setStudent(student);
        Attendance saved = attendanceRepo.save(a);
        return toBean(saved);
    }

    @Override
    public AttendanceBean update(Long id, AttendanceBean bean) {
        Attendance existing = attendanceRepo.findById(id)
                .orElseThrow(() -> new ServiceException("Attendance record not found"));

        // If changing student or date ensure uniqueness constraint not violated
        Long newStudentId = bean.getStudentId() != null ? bean.getStudentId() : (existing.getStudent() != null ? existing.getStudent().getId() : null);
        LocalDate newDate = bean.getAttendanceDate() != null ? bean.getAttendanceDate() : existing.getAttendanceDate();

        // if changed  & sme other record exists  ---- error
        attendanceRepo.findByStudent_IdAndAttendanceDate(newStudentId, newDate)
                .ifPresent(found -> { if (!found.getId().equals(id)) throw new ServiceException("Another attendance record exists for this student on that date"); });

        // update fields
        if (bean.getStudentId() != null && !bean.getStudentId().equals(existing.getStudent().getId())) {
            Student s = studentRepo.findById(bean.getStudentId()).orElseThrow(() -> new ServiceException("Student not found"));
            existing.setStudent(s);
        }
        if (bean.getAttendanceDate() != null) existing.setAttendanceDate(bean.getAttendanceDate());
        if (bean.getStatus() != null) {
            try { existing.setStatus(AttendanceStatus.valueOf(bean.getStatus())); }
            catch (IllegalArgumentException ex) { throw new ServiceException("Invalid status. Allowed: PRESENT, ABSENT"); }
        }

        Attendance saved = attendanceRepo.save(existing);
        return toBean(saved);
    }

    @Override
    public boolean delete(Long id) {
        if (!attendanceRepo.existsById(id)) throw new ServiceException("Attendance not found");
        attendanceRepo.deleteById(id);
        return true;
    }

    @Override
    public AttendanceBean findById(Long id) {
        return attendanceRepo.findById(id).map(this::toBean).orElse(null);
    }

    @Override
    public List<AttendanceBean> findAll() {
        return attendanceRepo.findAll().stream().map(this::toBean).collect(Collectors.toList());
    }

    @Override
    public List<AttendanceBean> findByDate(LocalDate date) {
        return attendanceRepo.findByAttendanceDate(date).stream().map(this::toBean).collect(Collectors.toList());
    }

    @Override
    public List<AttendanceBean> findByStudentId(Long studentId) {
        return attendanceRepo.findByStudent_Id(studentId).stream().map(this::toBean).collect(Collectors.toList());
    }

    @Override
    public boolean existsForStudentOnDate(Long studentId, LocalDate date) {
        return attendanceRepo.existsByStudent_IdAndAttendanceDate(studentId, date);
    }
}