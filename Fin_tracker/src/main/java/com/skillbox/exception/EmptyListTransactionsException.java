package com.skillbox.exception;

public class EmptyListTransactionsException extends RuntimeException {
    public EmptyListTransactionsException(String message) {
        super(message);
    }
}
