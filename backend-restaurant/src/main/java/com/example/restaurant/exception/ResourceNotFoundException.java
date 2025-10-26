package com.example.restaurant.exception;

public class ResourceNotFoundException extends ReservationServiceException{
    public ResourceNotFoundException(String message) {
        super(message, 404);
    }
}
