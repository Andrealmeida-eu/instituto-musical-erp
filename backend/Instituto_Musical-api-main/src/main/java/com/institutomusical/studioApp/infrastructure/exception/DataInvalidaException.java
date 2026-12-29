package com.institutomusical.studioApp.infrastructure.exception;

public class DataInvalidaException extends RuntimeException {
    public DataInvalidaException(String message) {
        super(message);
    }
}