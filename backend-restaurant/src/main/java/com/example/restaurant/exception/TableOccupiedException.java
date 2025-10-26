package com.example.restaurant.exception;

public class TableOccupiedException extends RuntimeException{
    public TableOccupiedException(String tableId) {
        super("Table with ID " + tableId + " is already occupied.");
    }
}
