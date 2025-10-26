package com.example.restaurant.exception;

public class WaiterRestaurantMismatchException extends RuntimeException{
    public WaiterRestaurantMismatchException(String waiterId, String waiterRestaurantId, String reservationRestaurantId) {
        super(String.format(
                "Waiter '%s' (assigned to restaurant '%s') cannot create reservations for restaurant '%s'.",
                waiterId,
                waiterRestaurantId,
                reservationRestaurantId
        ));
    }
}
