package com.example.restaurant.exception;

public class ReservationDateOutOfRangeException extends ReservationServiceException {
    public ReservationDateOutOfRangeException(String message) {
        super(message, 400);
    }
}
