package com.example.demo;

import org.springframework.http.HttpStatus;

public class WrongNameInputException extends MemberException {

    public WrongNameInputException(ErrorCode errorCode, HttpStatus status) {
        super(errorCode, status);
    }
}
