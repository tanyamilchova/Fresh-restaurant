package com.example.restaurant.exception;

public class UnauthorizedException extends ReservationServiceException {
    public UnauthorizedException(String message) {
        super(message, 403);
    }
}
