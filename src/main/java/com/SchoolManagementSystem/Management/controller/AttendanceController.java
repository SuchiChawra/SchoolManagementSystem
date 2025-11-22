package com.SchoolManagementSystem.Management.controller;

import com.SchoolManagementSystem.Management.beans.AttendanceBean;
import com.SchoolManagementSystem.Management.service.interfaces.AttendanceServiceInterface;
import com.SchoolManagementSystem.Management.utils.ApiResponse;
import jakarta.validation.Valid;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

@RestController
@RequestMapping("/attendances")
public class AttendanceController {

    private final AttendanceServiceInterface service;

    public AttendanceController(AttendanceServiceInterface service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse> create(
            @Valid @RequestBody AttendanceBean bean,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            String message = bindingResult.getFieldError().getDefaultMessage();
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.BAD_REQUEST.value(), null, message);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(api);
        }

        try {
            AttendanceBean saved = service.create(bean);

            ApiResponse api = new ApiResponse(true, false, HttpStatus.OK.value(),
                    saved, "Attendance created successfully");

            return ResponseEntity.ok(api);

        } catch (ServiceException ex) {
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.BAD_REQUEST.value(), null, ex.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(api);

        } catch (Exception ex) {
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.INTERNAL_SERVER_ERROR.value(), null,
                    "Something went wrong. Please try again.");
            return ResponseEntity.internalServerError().body(api);
        }
    }

    @GetMapping("/getAll")
    public ResponseEntity<ApiResponse> all() {
        try {
            List<AttendanceBean> list = service.findAll();
            ApiResponse api = new ApiResponse(true, false,
                    HttpStatus.OK.value(), list,
                    "Attendance list fetched successfully");

            return ResponseEntity.ok(api);

        } catch (Exception ex) {
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    null, "Something went wrong.");
            return ResponseEntity.internalServerError().body(api);
        }
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ApiResponse> one(@PathVariable Long id) {
        try {
            AttendanceBean bean = service.findById(id);

            ApiResponse api = new ApiResponse(true, false, HttpStatus.OK.value(),
                    bean, "Attendance details fetched successfully");

            return ResponseEntity.ok(api);

        } catch (ServiceException ex) {
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.BAD_REQUEST.value(), null, ex.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(api);

        } catch (Exception ex) {
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    null, "Something went wrong.");
            return ResponseEntity.internalServerError().body(api);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody AttendanceBean bean,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            String message = bindingResult.getFieldError().getDefaultMessage();
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.BAD_REQUEST.value(), null, message);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(api);
        }

        try {
            AttendanceBean updated = service.update(id, bean);

            ApiResponse api = new ApiResponse(true, false,
                    HttpStatus.OK.value(), updated,
                    "Attendance updated successfully");

            return ResponseEntity.ok(api);

        } catch (ServiceException ex) {
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.BAD_REQUEST.value(), null, ex.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(api);

        } catch (Exception ex) {
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    null, "Something went wrong.");
            return ResponseEntity.internalServerError().body(api);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable Long id) {
        try {
            service.delete(id);

            ApiResponse api = new ApiResponse(true, false,
                    HttpStatus.OK.value(), null,
                    "Attendance deleted successfully");

            return ResponseEntity.ok(api);

        } catch (ServiceException ex) {
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.BAD_REQUEST.value(), null, ex.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(api);

        } catch (Exception ex) {
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    null, "Something went wrong.");
            return ResponseEntity.internalServerError().body(api);
        }
    }

    @GetMapping("/by-date/{date}")
    public ResponseEntity<ApiResponse> byDate(@PathVariable String date) {
        try {
            LocalDate d = LocalDate.parse(date);

            List<AttendanceBean> list = service.findByDate(d);

            ApiResponse api = new ApiResponse(true, false,
                    HttpStatus.OK.value(), list,
                    "Attendance list fetched for date");

            return ResponseEntity.ok(api);

        } catch (DateTimeParseException e) {
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.BAD_REQUEST.value(), null,
                    "Invalid date format. Use yyyy-MM-dd");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(api);

        } catch (Exception ex) {
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    null, "Something went wrong.");
            return ResponseEntity.internalServerError().body(api);
        }
    }

    @GetMapping("/by-student/{studentId}")
    public ResponseEntity<ApiResponse> byStudent(@PathVariable Long studentId) {
        try {
            List<AttendanceBean> list = service.findByStudentId(studentId);

            ApiResponse api = new ApiResponse(true, false,
                    HttpStatus.OK.value(), list,
                    "Attendance fetched for student");

            return ResponseEntity.ok(api);

        } catch (Exception ex) {
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    null, "Something went wrong.");
            return ResponseEntity.internalServerError().body(api);
        }
    }

    @GetMapping("/exists/{studentId}/{date}")
    public ResponseEntity<ApiResponse> exists(
            @PathVariable Long studentId,
            @PathVariable String date) {

        try {
            LocalDate d = LocalDate.parse(date);
            Boolean exists = service.existsForStudentOnDate(studentId, d);

            ApiResponse api = new ApiResponse(true, false,
                    HttpStatus.OK.value(), exists,
                    "Attendance existence check completed.");

            return ResponseEntity.ok(api);

        } catch (DateTimeParseException e) {
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.BAD_REQUEST.value(), null,
                    "Invalid date format. Use yyyy-MM-dd");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(api);

        } catch (Exception ex) {
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    null, "Something went wrong.");
            return ResponseEntity.internalServerError().body(api);
        }
    }
}
