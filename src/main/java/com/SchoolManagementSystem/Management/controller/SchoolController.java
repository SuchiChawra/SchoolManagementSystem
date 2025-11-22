package com.SchoolManagementSystem.Management.controller;
import com.SchoolManagementSystem.Management.beans.SchoolBean;
import com.SchoolManagementSystem.Management.service.interfaces.SchoolServiceInterface;
import com.SchoolManagementSystem.Management.utils.ApiResponse;
import jakarta.validation.Valid;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/schools")
public class SchoolController {

    private final SchoolServiceInterface schoolService;
    //constructor injection
    public SchoolController(SchoolServiceInterface service)
    {
        this.schoolService = service;
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse> create(@Valid @RequestBody SchoolBean bean, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            String errorMessage = bindingResult.getFieldError().getDefaultMessage();
            ApiResponse response = new ApiResponse(false, true, HttpStatus.BAD_REQUEST.value(), null, errorMessage);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        try {
            SchoolBean saved = schoolService.create(bean);
            ApiResponse response = new ApiResponse(true, false, HttpStatus.OK.value(), saved,
                    "School created successfully");
            return ResponseEntity.ok(response);
        } catch (ServiceException se) {
            ApiResponse apiResponse = new ApiResponse(false, true, HttpStatus.INTERNAL_SERVER_ERROR.value(), null,
                    se.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(apiResponse);
        } catch (Exception ex) {
            ApiResponse apiResponse = new ApiResponse(false, true, HttpStatus.INTERNAL_SERVER_ERROR.value(), null,
                    "Something went wrong. Please contact support.");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(apiResponse);
        }
    }

    @GetMapping("/getAll")
    public ResponseEntity<ApiResponse> getAll(@PathVariable Long id) {
        try {
            List<SchoolBean> list = schoolService.findAll();
            ApiResponse response = new ApiResponse(true, false, HttpStatus.OK.value(), list,
                    "School list fetched successfully.");
            return ResponseEntity.ok(response);
        } catch (ServiceException se) {
            ApiResponse apiResponse = new ApiResponse(false, true, HttpStatus.INTERNAL_SERVER_ERROR.value(), null,
                    se.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(apiResponse);
        } catch (Exception ex) {
            ApiResponse apiResponse = new ApiResponse(false, true, HttpStatus.INTERNAL_SERVER_ERROR.value(), null,
                    "Something went wrong. Please contact support.");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(apiResponse);
        }
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ApiResponse> getById(@PathVariable Long id, @Valid @RequestBody SchoolBean bean,
                                               BindingResult bindingResult) {
        try {
            SchoolBean update = schoolService.findById(id);
            ApiResponse response = new ApiResponse(true, false, HttpStatus.OK.value(), bean,
                    "School details fetched successfully.");
            return ResponseEntity.ok(response);
        } catch (ServiceException se) {
            ApiResponse apiResponse = new ApiResponse(false, true, HttpStatus.INTERNAL_SERVER_ERROR.value(), null,
                    se.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(apiResponse);
        } catch (Exception ex) {
            ApiResponse apiResponse = new ApiResponse(false, true, HttpStatus.INTERNAL_SERVER_ERROR.value(), null,
                    "Something went wrong. Please contact support.");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(apiResponse);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> update(@PathVariable Long id, @Valid @RequestBody SchoolBean bean,
                                              BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            String errorMessage = bindingResult.getFieldError().getDefaultMessage();
            ApiResponse response = new ApiResponse(false, true, HttpStatus.BAD_REQUEST.value(), null, errorMessage);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        try {
            SchoolBean updated = schoolService.update(id, bean);
            ApiResponse response = new ApiResponse(true, false, HttpStatus.OK.value(), updated,
                    "School updated successfully");
            return ResponseEntity.ok(response);
        } catch (ServiceException se) {
            ApiResponse apiResponse = new ApiResponse(false, true, HttpStatus.INTERNAL_SERVER_ERROR.value(), null,
                    se.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(apiResponse);
        } catch (Exception ex) {
            ApiResponse apiResponse = new ApiResponse(false, true, HttpStatus.INTERNAL_SERVER_ERROR.value(), null,
                    "Something went wrong. Please contact support.");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(apiResponse);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable Long id) {
        try {
            schoolService.delete(id);
            ApiResponse response = new ApiResponse(true, false, HttpStatus.OK.value(), null,
                    "School deleted successfully");
            return ResponseEntity.ok(response);
        } catch (ServiceException se) {
            ApiResponse apiResponse = new ApiResponse(false, true, HttpStatus.INTERNAL_SERVER_ERROR.value(), null,
                    se.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(apiResponse);
        } catch (Exception ex) {
            ApiResponse apiResponse = new ApiResponse(false, true, HttpStatus.INTERNAL_SERVER_ERROR.value(), null,
                    "Something went wrong. Please contact support.");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(apiResponse);
        }
    }
}
