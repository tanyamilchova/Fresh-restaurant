package com.example.restaurant.exception;

public class TableCapacityExceededException extends RuntimeException{
    public TableCapacityExceededException() {
        super("Number of guests exceeds table capacity.");
    }
}
