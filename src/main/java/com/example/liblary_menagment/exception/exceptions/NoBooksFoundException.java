package com.example.liblary_menagment.exception.exceptions;

public class NoBooksFoundException extends RuntimeException {
    public NoBooksFoundException(String message) {
        super(message);
    }
}
