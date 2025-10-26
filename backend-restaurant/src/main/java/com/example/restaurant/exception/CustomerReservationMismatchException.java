package com.example.restaurant.exception;

public class CustomerReservationMismatchException extends RuntimeException{
    public CustomerReservationMismatchException() {
        super("Customer does not match the reservation");
    }
}
