package com.example.restaurant.exception;

public class InvalidClientEmailException extends ReservationServiceException{
    public InvalidClientEmailException(String message) {
        super(message, 400);
    }
}
