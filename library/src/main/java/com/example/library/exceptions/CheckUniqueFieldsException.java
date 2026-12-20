package com.example.library.exceptions;

public class CheckUniqueFieldsException extends RuntimeException {
    public <T> CheckUniqueFieldsException(Class<T> cls, String message) {
        super(message);
    }
}
