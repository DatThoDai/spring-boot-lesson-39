package com.dat.springboot_buoi39.bai5.exceptions;

public class BadRequestException extends BaseException {
    public BadRequestException(String message) {
        super(message, 400);
    }
}
