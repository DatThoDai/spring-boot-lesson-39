package com.dat.springboot_buoi39.bai5.exceptions;

import lombok.Getter;

@Getter
public class BaseException extends RuntimeException {
    private final int statusCode;
    public BaseException(String message, int statusCode) {
        super(message);
        this.statusCode = statusCode;
    }
}
