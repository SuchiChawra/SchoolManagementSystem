package com.SchoolManagementSystem.Management.controller;

import com.SchoolManagementSystem.Management.beans.SubjectBean;
import com.SchoolManagementSystem.Management.service.interfaces.SubjectServiceInterface;
import com.SchoolManagementSystem.Management.utils.ApiResponse;
import jakarta.validation.Valid;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subjects")
public class SubjectController {

    private final SubjectServiceInterface service;

    public SubjectController(SubjectServiceInterface service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse> create(
            @Valid @RequestBody SubjectBean bean,
            BindingResult bindingResult) {

        // Validation error handling
        if (bindingResult.hasErrors()) {
            String message = bindingResult.getFieldError().getDefaultMessage();
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.BAD_REQUEST.value(), null, message);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(api);
        }

        try {
            SubjectBean saved = service.create(bean);
            ApiResponse response = new ApiResponse(true, false,
                    HttpStatus.OK.value(), saved, "Subject created successfully");
            return ResponseEntity.ok(response);

        } catch (ServiceException ex) {
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.BAD_REQUEST.value(), null, ex.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(api);

        } catch (Exception ex) {
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.INTERNAL_SERVER_ERROR.value(), null,
                    "Something went wrong. Please try again later.");
            return ResponseEntity.internalServerError().body(api);
        }
    }

    @GetMapping("/getAll")
    public ResponseEntity<ApiResponse> all() {
        try {
            List<SubjectBean> list = service.findAll();
            ApiResponse response = new ApiResponse(true, false,
                    HttpStatus.OK.value(), list, "Subject list fetched successfully.");
            return ResponseEntity.ok(response);

        } catch (Exception ex) {
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.INTERNAL_SERVER_ERROR.value(), null,
                    "Something went wrong.");
            return ResponseEntity.internalServerError().body(api);
        }
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ApiResponse> one(@PathVariable Long id) {
        try {
            SubjectBean bean = service.findById(id);
            ApiResponse response = new ApiResponse(true, false,
                    HttpStatus.OK.value(), bean, "Subject details fetched successfully.");
            return ResponseEntity.ok(response);

        } catch (ServiceException ex) {
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.BAD_REQUEST.value(), null, ex.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(api);

        } catch (Exception ex) {
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.INTERNAL_SERVER_ERROR.value(), null,
                    "Something went wrong.");
            return ResponseEntity.internalServerError().body(api);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody SubjectBean bean,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            String message = bindingResult.getFieldError().getDefaultMessage();
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.BAD_REQUEST.value(), null, message);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(api);
        }

        try {
            SubjectBean updated = service.update(id, bean);

            ApiResponse response = new ApiResponse(true, false,
                    HttpStatus.OK.value(), updated, "Subject updated successfully");

            return ResponseEntity.ok(response);

        } catch (ServiceException ex) {
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.BAD_REQUEST.value(), null, ex.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(api);

        } catch (Exception ex) {
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.INTERNAL_SERVER_ERROR.value(), null,
                    "Something went wrong.");
            return ResponseEntity.internalServerError().body(api);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable Long id) {
        try {
            service.delete(id);

            ApiResponse response = new ApiResponse(true, false,
                    HttpStatus.OK.value(), null, "Subject deleted successfully");

            return ResponseEntity.ok(response);

        } catch (ServiceException ex) {
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.BAD_REQUEST.value(), null, ex.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(api);

        } catch (Exception ex) {
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.INTERNAL_SERVER_ERROR.value(), null,
                    "Something went wrong.");
            return ResponseEntity.internalServerError().body(api);
        }
    }

    @GetMapping("/exists/{classId}/{name}")
    public ResponseEntity<ApiResponse> exists(
            @PathVariable Long classId,
            @PathVariable String name) {

        try {
            Boolean exists = service.existsByClassAndName(classId, name);

            ApiResponse response = new ApiResponse(true, false,
                    HttpStatus.OK.value(), exists,
                    "Subject existence check completed.");

            return ResponseEntity.ok(response);

        } catch (Exception ex) {
            ApiResponse api = new ApiResponse(false, true,
                    HttpStatus.INTERNAL_SERVER_ERROR.value(), null,
                    "Something went wrong.");
            return ResponseEntity.internalServerError().body(api);
        }
    }
}
