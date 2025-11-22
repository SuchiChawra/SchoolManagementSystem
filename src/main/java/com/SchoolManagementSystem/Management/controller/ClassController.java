package com.SchoolManagementSystem.Management.controller;

import com.SchoolManagementSystem.Management.beans.ClassBean;
import com.SchoolManagementSystem.Management.service.interfaces.ClassServiceInterface;
import com.SchoolManagementSystem.Management.utils.ApiResponse;
import jakarta.validation.Valid;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/classes")
public class ClassController {

    private final ClassServiceInterface classService;

    public ClassController(ClassServiceInterface classService) {
        this.classService = classService;
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse> create(
            @Valid @RequestBody ClassBean bean,
            BindingResult bindingResult) {

        // ❗ Validation error handling
        if (bindingResult.hasErrors()) {
            String message = bindingResult.getFieldError().getDefaultMessage();
            ApiResponse response = new ApiResponse(false, true,
                    HttpStatus.BAD_REQUEST.value(), null, message);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        try {
            ClassBean saved = classService.create(bean);
            ApiResponse response = new ApiResponse(true, false,
                    HttpStatus.OK.value(), saved, "Class created successfully");
            return ResponseEntity.ok(response);

        } catch (ServiceException ex) {
            ApiResponse response = new ApiResponse(false, true,
                    HttpStatus.BAD_REQUEST.value(), null, ex.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

        } catch (Exception ex) {
            ApiResponse response = new ApiResponse(false, true,
                    HttpStatus.INTERNAL_SERVER_ERROR.value(), null,
                    "Something went wrong. Please try again later.");
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @GetMapping("/getAll")
    public ResponseEntity<ApiResponse> all() {
        try {
            List<ClassBean> list = classService.findAll();
            ApiResponse response = new ApiResponse(true, false,
                    HttpStatus.OK.value(), list, "Class list fetched successfully.");
            return ResponseEntity.ok(response);

        } catch (Exception ex) {
            ApiResponse response = new ApiResponse(false, true,
                    HttpStatus.INTERNAL_SERVER_ERROR.value(), null,
                    "Something went wrong.");
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ApiResponse> findClass(@PathVariable Long id) {
        try {
            ClassBean bean = classService.findById(id);

            ApiResponse response = new ApiResponse(true, false,
                    HttpStatus.OK.value(), bean, "Class details fetched successfully.");

            return ResponseEntity.ok(response);

        } catch (ServiceException ex) {
            ApiResponse response = new ApiResponse(false, true,
                    HttpStatus.BAD_REQUEST.value(), null, ex.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

        } catch (Exception ex) {
            ApiResponse response = new ApiResponse(false, true,
                    HttpStatus.INTERNAL_SERVER_ERROR.value(), null,
                    "Something went wrong.");
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody ClassBean bean,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            String message = bindingResult.getFieldError().getDefaultMessage();
            ApiResponse response = new ApiResponse(false, true,
                    HttpStatus.BAD_REQUEST.value(), null, message);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        try {
            ClassBean updated = classService.update(id, bean);
            ApiResponse response = new ApiResponse(true, false,
                    HttpStatus.OK.value(), updated,
                    "Class updated successfully");
            return ResponseEntity.ok(response);

        } catch (ServiceException ex) {
            ApiResponse response = new ApiResponse(false, true,
                    HttpStatus.BAD_REQUEST.value(), null, ex.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

        } catch (Exception ex) {
            ApiResponse response = new ApiResponse(false, true,
                    HttpStatus.INTERNAL_SERVER_ERROR.value(), null,
                    "Something went wrong.");
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable Long id) {
        try {
            classService.delete(id);

            ApiResponse response = new ApiResponse(true, false,
                    HttpStatus.OK.value(), null,
                    "Class deleted successfully");
            return ResponseEntity.ok(response);

        } catch (ServiceException ex) {
            ApiResponse response = new ApiResponse(false, true,
                    HttpStatus.BAD_REQUEST.value(), null, ex.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

        } catch (Exception ex) {
            ApiResponse response = new ApiResponse(false, true,
                    HttpStatus.INTERNAL_SERVER_ERROR.value(), null,
                    "Something went wrong.");
            return ResponseEntity.internalServerError().body(response);
        }
    }
}