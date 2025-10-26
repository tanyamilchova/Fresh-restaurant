package com.example.restaurant.exception;

public class PreorderNotFoundException extends RuntimeException{
    public PreorderNotFoundException() {
        super("Preorder not found");
    }
}
