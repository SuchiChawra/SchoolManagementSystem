package com.SchoolManagementSystem.Management.controller;

import com.SchoolManagementSystem.Management.beans.TeacherBean;
import com.SchoolManagementSystem.Management.service.interfaces.TeacherServiceInterface;
import com.SchoolManagementSystem.Management.utils.ApiResponse;
import jakarta.validation.Valid;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teachers")
public class TeacherController {

    private final TeacherServiceInterface service;

    public TeacherController(TeacherServiceInterface service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse> create(
            @Valid @RequestBody TeacherBean bean,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            String message = bindingResult.getFieldError().getDefaultMessage();
            ApiResponse response = new ApiResponse(false, true, HttpStatus.BAD_REQUEST.value(),
                    null, message);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        try {
            TeacherBean saved = service.create(bean);
            ApiResponse response = new ApiResponse(true, false, HttpStatus.OK.value(),
                    saved, "Teacher created successfully");
            return ResponseEntity.ok(response);

        } catch (ServiceException se) {
            ApiResponse response = new ApiResponse(false, true, HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    null, se.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);

        } catch (Exception ex) {
            ApiResponse response = new ApiResponse(false, true, HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    null, "Something went wrong. Please try again later.");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/getAll")
    public ResponseEntity<ApiResponse> all() {
        try {
            List<TeacherBean> list = service.findAll();
            ApiResponse response = new ApiResponse(true, false, HttpStatus.OK.value(),
                    list, "Teacher list fetched successfully.");
            return ResponseEntity.ok(response);

        } catch (Exception ex) {
            ApiResponse response = new ApiResponse(false, true, HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    null, "Something went wrong.");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ApiResponse> one(@PathVariable Long id) {
        try {
            TeacherBean bean = service.findById(id);
            ApiResponse response = new ApiResponse(true, false, HttpStatus.OK.value(),
                    bean, "Teacher details fetched successfully.");
            return ResponseEntity.ok(response);

        } catch (Exception ex) {
            ApiResponse response = new ApiResponse(false, true, HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    null, "Something went wrong.");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody TeacherBean bean,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            String message = bindingResult.getFieldError().getDefaultMessage();
            ApiResponse response = new ApiResponse(false, true, HttpStatus.BAD_REQUEST.value(),
                    null, message);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        try {
            TeacherBean updated = service.update(id, bean);
            ApiResponse response = new ApiResponse(true, false, HttpStatus.OK.value(),
                    updated, "Teacher updated successfully");
            return ResponseEntity.ok(response);

        } catch (Exception ex) {
            ApiResponse response = new ApiResponse(false, true, HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    null, "Something went wrong.");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable Long id) {
        try {
            service.delete(id);
            ApiResponse response = new ApiResponse(true, false, HttpStatus.OK.value(),
                    null, "Teacher deleted successfully");
            return ResponseEntity.ok(response);

        } catch (Exception ex) {
            ApiResponse response = new ApiResponse(false, true, HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    null, "Something went wrong.");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/existsByEmail/{email}")
    public ResponseEntity<ApiResponse> existsByEmail(@PathVariable String email) {
        try {
            Boolean exists = service.existsByEmail(email);
            ApiResponse response = new ApiResponse(true, false, HttpStatus.OK.value(),
                    exists, "Email existence check completed.");
            return ResponseEntity.ok(response);

        } catch (Exception ex) {
            ApiResponse response = new ApiResponse(false, true, HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    null, "Something went wrong.");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/existsByPhone/{phone}")
    public ResponseEntity<ApiResponse> existsByPhone(@PathVariable String phone) {
        try {
            Boolean exists = service.existsByPhone(phone);
            ApiResponse response = new ApiResponse(true, false, HttpStatus.OK.value(),
                    exists, "Phone number existence check completed.");
            return ResponseEntity.ok(response);

        } catch (Exception ex) {
            ApiResponse response = new ApiResponse(false, true, HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    null, "Something went wrong.");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
