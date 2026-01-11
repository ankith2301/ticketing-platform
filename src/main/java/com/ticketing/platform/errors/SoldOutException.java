package com.ticketing.platform.errors;

public class SoldOutException extends RuntimeException {
    public SoldOutException(String msg) { super(msg); }
}
