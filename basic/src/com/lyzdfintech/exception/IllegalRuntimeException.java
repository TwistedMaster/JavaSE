package com.lyzdfintech.exception;

public class IllegalRuntimeException extends RuntimeException {
    public IllegalRuntimeException() {
    }

    public IllegalRuntimeException(String message) {
        super(message);
    }
}
