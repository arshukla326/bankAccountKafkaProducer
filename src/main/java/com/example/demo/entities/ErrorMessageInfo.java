package com.example.demo.entities;

public class ErrorMessageInfo {
    private String message;
    private int status;
    private String error;
    private String path;

    public ErrorMessageInfo(String message, int status, String error, String path) {
        this.message = message;
        this.status = status;
        this.error = error;
        this.path = path;
    }

    public String getMessage() {
        return message;
    }

    public int getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }

    public String getPath() {
        return path;
    }
}
