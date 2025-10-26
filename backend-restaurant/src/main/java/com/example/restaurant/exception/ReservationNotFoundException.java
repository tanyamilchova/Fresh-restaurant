package com.example.restaurant.exception;

public class ReservationNotFoundException extends RuntimeException{
    public ReservationNotFoundException(){
        super("Reservation not found");
    }
}
