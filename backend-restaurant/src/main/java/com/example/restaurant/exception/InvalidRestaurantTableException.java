package com.example.restaurant.exception;

public class InvalidRestaurantTableException extends ReservationServiceException{
    public InvalidRestaurantTableException(String message){
        super(message, 400);
    }
}
