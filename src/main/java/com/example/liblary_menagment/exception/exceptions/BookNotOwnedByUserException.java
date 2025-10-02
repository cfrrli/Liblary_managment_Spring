package com.example.liblary_menagment.exception.exceptions;

public class BookNotOwnedByUserException extends RuntimeException {
    public BookNotOwnedByUserException(String message) {
        super(message);
    }
}
