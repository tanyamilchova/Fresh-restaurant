package com.example.restaurant.exception;

public class WaiterAlreadyExistsException extends RuntimeException {
    public WaiterAlreadyExistsException(String firstName, String lastName) {
        super("Waiter " + firstName + " " + lastName + " already exists");
    }
}
