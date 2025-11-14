package com.dat.springboot_buoi39.bai5.exceptions;

public class UnauthorizedException extends BaseException {
    public UnauthorizedException(String message) {
        super(message, 401);
    }
}
