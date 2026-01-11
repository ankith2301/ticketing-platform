package com.ticketing.platform.errors;

public class LimitReachedException extends RuntimeException {
    public LimitReachedException(String msg) { super(msg); }
}
