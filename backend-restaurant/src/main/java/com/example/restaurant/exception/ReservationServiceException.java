package com.example.restaurant.exception;

public abstract class ReservationServiceException extends RuntimeException{
    private final int httpStatus;

    public ReservationServiceException(String message, int httpStatus) {
        super(message);
        this.httpStatus = httpStatus;
    }

    public int getHttpStatus() {
        return httpStatus;
    }
}
