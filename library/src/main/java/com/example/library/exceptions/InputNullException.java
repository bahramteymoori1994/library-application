package com.example.library.exceptions;

public class InputNullException extends RuntimeException {
    public <T> InputNullException(Class<T> cls, String message) {
        super(message);
    }
}
