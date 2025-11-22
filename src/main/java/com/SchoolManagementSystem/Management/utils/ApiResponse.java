package com.SchoolManagementSystem.Management.utils;

public class ApiResponse implements java.io.Serializable {
    private boolean success;
    private boolean isException;
    private int statusCode;
    private Object result;
    private String message;

    public ApiResponse() {
        this.success = false;
        this.isException = false;
        this.statusCode = 0;
        this.result = null;
        this.message = "";
    }

    public ApiResponse(boolean success, boolean isException, int statusCode, Object result, String message) {
        this.success = success;
        this.isException = isException;
        this.statusCode = statusCode;
        this.result = result;
        this.message = message;
    }

    // Getters and setters
    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public boolean isException() {
        return isException;
    }

    public void setException(boolean isException) {
        this.isException = isException;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public Object getResult() {
        return result;
    }

    public void setResult(Object result) {
        this.result = result;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

