package br.com.posys.api.application.common;

import java.time.Instant;

public class BaseResponse {
    private Instant timestamps;
    private int status;
    private String message;

    public BaseResponse(Instant timestamps, int status, String message) {
        this.timestamps = timestamps;
        this.status = status;
        this.message = message;
    }

    public Instant getTimestamps() {
        return timestamps;
    }

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}
