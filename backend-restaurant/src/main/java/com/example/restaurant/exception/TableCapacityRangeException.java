package com.example.restaurant.exception;

public class TableCapacityRangeException extends ReservationServiceException{
    public TableCapacityRangeException(String message){
        super(message, 400);
    }
}
