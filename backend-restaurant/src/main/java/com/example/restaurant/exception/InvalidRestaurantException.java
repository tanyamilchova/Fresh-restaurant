package com.example.restaurant.exception;

public class InvalidRestaurantException extends ReservationServiceException{
    public InvalidRestaurantException(String message){
        super(message, 400);
    }
}
