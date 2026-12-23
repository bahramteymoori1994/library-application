package com.example.library.exceptions;

public class ReferenceNameNotFoundException extends RuntimeException {
    public <T> ReferenceNameNotFoundException(Class<T> cls, String message) {
        super(message);
    }
}
