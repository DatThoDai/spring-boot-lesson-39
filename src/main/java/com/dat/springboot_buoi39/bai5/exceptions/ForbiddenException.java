package com.dat.springboot_buoi39.bai5.exceptions;

public class ForbiddenException extends BaseException {
    public ForbiddenException(String message) {
        super(message, 403);
    }
}
