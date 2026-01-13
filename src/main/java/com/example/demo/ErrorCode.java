package com.example.demo;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ErrorCode {
    WRONG_NAME_INPUT("VAL", "이름 입력값이 유효하지 않음"),
    ALREADY_EXISTS("USR", "이미 존재하는 멤버");

    private final String code;
    private final String message;
}
