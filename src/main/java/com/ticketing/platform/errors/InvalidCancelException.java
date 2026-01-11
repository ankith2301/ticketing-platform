package com.ticketing.platform.errors;

public class InvalidCancelException extends RuntimeException {
    public InvalidCancelException(String msg) { super(msg); }
}
