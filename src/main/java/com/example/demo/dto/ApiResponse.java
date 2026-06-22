package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse {

    private String message;
    private int status;
    private Object token;
    private Object data;

    public ApiResponse(String message, int status) {
        this.message = message;
        this.status = status;
    }

    public ApiResponse(String message, int status, Object data) {
        this.message = message;
        this.status = status;
        this.data = data;
    }

    public ApiResponse(String message, int status, Object data, Object token) {
        this.message = message;
        this.status = status;
        this.data = data;
        this.token = token;
    }

    public String getMessage() { return message; }
    public int getStatus() { return status; }
    public Object getToken() { return token; }
    public Object getData() { return data; }
}
