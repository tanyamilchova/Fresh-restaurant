package com.example.restaurant.exception;

public class InvalidDateTimeException extends ReservationServiceException{
    public InvalidDateTimeException(String message){
        super(message, 400);
    }
}
