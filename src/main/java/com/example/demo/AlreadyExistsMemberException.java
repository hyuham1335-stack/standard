package com.example.demo;

import org.springframework.http.HttpStatus;

public class AlreadyExistsMemberException extends MemberException{
    public AlreadyExistsMemberException(ErrorCode errorCode, HttpStatus status) {
        super(errorCode,status);
    }
}
