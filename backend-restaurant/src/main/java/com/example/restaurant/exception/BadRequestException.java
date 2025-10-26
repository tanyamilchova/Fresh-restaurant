package com.example.restaurant.exception;

public class BadRequestException extends ReservationServiceException{
    public BadRequestException(String message) {
        super(message, 400);
    }
}
