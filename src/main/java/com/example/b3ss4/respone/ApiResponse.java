package com.example.b3ss4.respone;

public class ApiResponse {
    private String message;
    private long timestamp;

    public ApiResponse(String message) {
        this.message = message;
        this.timestamp = System.currentTimeMillis();
    }

    // Getters là bắt buộc để Jackson có thể chuyển dịch sang JSON
    public String getMessage() { return message; }
    public long getTimestamp() { return timestamp; }
}