package com.skillbox.exception;

public class DateBeforeFirstTransactionException extends RuntimeException {
    public DateBeforeFirstTransactionException(String message) {
        super(message);
    }
}
