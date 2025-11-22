package com.SchoolManagementSystem.Management.controller;

import com.SchoolManagementSystem.Management.beans.StudentBean;
import com.SchoolManagementSystem.Management.service.interfaces.StudentServiceInterface;
import com.SchoolManagementSystem.Management.utils.ApiResponse;
import jakarta.validation.Valid;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentServiceInterface service;

    public StudentController(StudentServiceInterface service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse> create(
            @Valid @RequestBody StudentBean bean,
            BindingResult bindingResult) {

        // ❗ Validation errors
        if (bindingResult.hasErrors()) {
            String message = bindingResult.getFieldError().getDefaultMessage();
            ApiResponse response = new ApiResponse(false, true, HttpStatus.BAD_REQUEST.value(), null, message);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        try {
            StudentBean saved = service.create(bean);

            ApiResponse response = new ApiResponse(true, false, HttpStatus.OK.value(),
                    saved, "Student created successfully");

            return ResponseEntity.ok(response);

        } catch (ServiceException ex) {

            ApiResponse response = new ApiResponse(false, true, HttpStatus.BAD_REQUEST.value(),
                    null, ex.getMessage());

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

        } catch (Exception ex) {

            ApiResponse response = new ApiResponse(false, true, HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    null, "Something went wrong. Please try again later.");

            return ResponseEntity.internalServerError().body(response);
        }
    }

    @GetMapping("/getAll")
    public ResponseEntity<ApiResponse> all() {
        try {

            List<StudentBean> list = service.findAll();

            ApiResponse response = new ApiResponse(true, false, HttpStatus.OK.value(),
                    list, "Student list fetched successfully.");

            return ResponseEntity.ok(response);

        } catch (Exception ex) {

            ApiResponse response = new ApiResponse(false, true, HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    null, "Something went wrong.");

            return ResponseEntity.internalServerError().body(response);
        }
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ApiResponse> one(@PathVariable Long id) {
        try {

            StudentBean bean = service.findById(id);

            ApiResponse response = new ApiResponse(true, false, HttpStatus.OK.value(),
                    bean, "Student details fetched successfully.");

            return ResponseEntity.ok(response);

        } catch (ServiceException ex) {

            ApiResponse response = new ApiResponse(false, true, HttpStatus.BAD_REQUEST.value(),
                    null, ex.getMessage());

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

        } catch (Exception ex) {

            ApiResponse response = new ApiResponse(false, true, HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    null, "Something went wrong.");

            return ResponseEntity.internalServerError().body(response);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody StudentBean bean,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            String message = bindingResult.getFieldError().getDefaultMessage();
            ApiResponse response = new ApiResponse(false, true, HttpStatus.BAD_REQUEST.value(), null, message);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        try {

            StudentBean updated = service.update(id, bean);

            ApiResponse response = new ApiResponse(true, false, HttpStatus.OK.value(),
                    updated, "Student updated successfully");

            return ResponseEntity.ok(response);

        } catch (ServiceException ex) {

            ApiResponse response = new ApiResponse(false, true, HttpStatus.BAD_REQUEST.value(),
                    null, ex.getMessage());

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

        } catch (Exception ex) {

            ApiResponse response = new ApiResponse(false, true, HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    null, "Something went wrong.");

            return ResponseEntity.internalServerError().body(response);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable Long id) {
        try {

            service.delete(id);

            ApiResponse response = new ApiResponse(true, false, HttpStatus.OK.value(),
                    null, "Student deleted successfully");

            return ResponseEntity.ok(response);

        } catch (ServiceException ex) {

            ApiResponse response = new ApiResponse(false, true, HttpStatus.BAD_REQUEST.value(),
                    null, ex.getMessage());

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

        } catch (Exception ex) {

            ApiResponse response = new ApiResponse(false, true, HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    null, "Something went wrong.");

            return ResponseEntity.internalServerError().body(response);
        }
    }
}
