package com.example.restaurant.exception;

public class InvalidTimeRangeException extends ReservationServiceException {
    public InvalidTimeRangeException(String message) {
        super(message, 400);
    }
}