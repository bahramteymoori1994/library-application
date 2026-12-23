package com.example.library.exceptions;

public class IdNotFoundException extends RuntimeException {
    public <T> IdNotFoundException(Class<T> cls, String message) {
        super(message);
    }
}
