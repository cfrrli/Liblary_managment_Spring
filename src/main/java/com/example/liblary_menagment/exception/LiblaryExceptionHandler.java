package com.example.liblary_menagment.exception;

import com.example.liblary_menagment.dto.ExceptionDto;
import com.example.liblary_menagment.exception.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class LiblaryExceptionHandler {

    @ExceptionHandler(BookAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ExceptionDto handler(BookAlreadyExistsException bookAlreadyExistsException) {
        return new ExceptionDto(bookAlreadyExistsException.getMessage());
    }

    @ExceptionHandler(BookNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ExceptionDto handler(BookNotFoundException bookNotFoundException) {
        return new ExceptionDto(bookNotFoundException.getMessage());
    }

    @ExceptionHandler(NoBooksFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ExceptionDto handler(NoBooksFoundException noBooksFoundException) {
        return new ExceptionDto(noBooksFoundException.getMessage());
    }

    @ExceptionHandler(BookAlreadyBorrowedException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ExceptionDto handler(BookAlreadyBorrowedException bookAlreadyBorrowedException) {
        return new ExceptionDto(bookAlreadyBorrowedException.getMessage());
    }

    @ExceptionHandler(BookNotBorrowedException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ExceptionDto handler(BookNotBorrowedException bookNotBorrowedException) {
        return new ExceptionDto(bookNotBorrowedException.getMessage());
    }

    @ExceptionHandler(BookNotOwnedByUserException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ExceptionDto handler(BookNotOwnedByUserException bookNotOwnedByUserException) {
        return new ExceptionDto(bookNotOwnedByUserException.getMessage());
    }

    @ExceptionHandler(NoUsersFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ExceptionDto handler(NoUsersFoundException noUsersFoundException) {
        return new ExceptionDto(noUsersFoundException.getMessage());
    }

    @ExceptionHandler(UserNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ExceptionDto handler(UserNotFoundException userNotFoundException) {
        return new ExceptionDto(userNotFoundException.getMessage());
    }

    @ExceptionHandler(UsernameAlreadyTakenException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ExceptionDto handler(UsernameAlreadyTakenException usernameAlreadyTakenException) {
        return new ExceptionDto(usernameAlreadyTakenException.getMessage());
    }























}
