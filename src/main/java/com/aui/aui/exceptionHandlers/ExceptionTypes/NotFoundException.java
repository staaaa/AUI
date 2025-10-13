package com.aui.aui.exceptionHandlers.ExceptionTypes;

public class NotFoundException extends RuntimeException{
    public NotFoundException(String message) {
        super(message);
    }
}
