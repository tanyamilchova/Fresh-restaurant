package com.example.restaurant.exception;

public class ReservationCancelledException extends RuntimeException{
    public ReservationCancelledException() {
        super("Reservation is cancelled. You can't create a preorder.");
    }
}
