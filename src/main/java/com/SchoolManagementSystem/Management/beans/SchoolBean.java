package com.SchoolManagementSystem.Management.beans;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class SchoolBean {

    private Long id;

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name can be max 100 characters")
    private String name;

    @Size(max = 255, message = "Address can be max 255 characters")
    private String address;

    @Size(max = 20, message = "Contact number can be max 20 characters")
    private String contactNumber;

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }
}