package com.example.restaurant.exception;

public class WaiterNotFoundException extends RuntimeException{
    public WaiterNotFoundException() {
        super("Waiter not found");
    }

    public WaiterNotFoundException(String restaurantAddress) {
        super("No available waiter found for restaurant at: " + restaurantAddress);
    }
}
