package com.devlpjuan.userRegister.exception;

public class ConflictException extends RuntimeException {

    public ConflictException(String message) {
        super(message);
    }

    ConflictException(String message, Throwable throwable){
        super(message,throwable);
    }
}
