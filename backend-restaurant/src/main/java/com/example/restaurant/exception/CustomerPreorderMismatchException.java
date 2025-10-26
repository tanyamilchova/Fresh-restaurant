package com.example.restaurant.exception;

public class CustomerPreorderMismatchException extends RuntimeException{
    public CustomerPreorderMismatchException() {
        super("Customer does not match the preorder");
    }
}
