package com.example.numberbook;

public class ApiResponse {
    private boolean success;
    private String message;
    private int total;
    private int saved;

    // Constructeur par défaut
    public ApiResponse() {
    }

    // Getters
    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public int getTotal() {
        return total;
    }

    public int getSaved() {
        return saved;
    }

    // Setters
    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public void setSaved(int saved) {
        this.saved = saved;
    }
}