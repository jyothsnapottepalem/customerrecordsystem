package com.codegnan.web.exception;

public class CustomerNotFoundException extends Exception {

    public CustomerNotFoundException(String message) {
        super(message); // pass message to Exception class
    }
}