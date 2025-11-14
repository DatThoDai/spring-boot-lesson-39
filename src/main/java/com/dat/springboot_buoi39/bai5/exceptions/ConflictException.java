package com.dat.springboot_buoi39.bai5.exceptions;

public class ConflictException extends BaseException {
    public ConflictException(String message) {
        super(message, 409);
    }
}
