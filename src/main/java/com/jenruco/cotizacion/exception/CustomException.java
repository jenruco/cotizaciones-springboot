package com.jenruco.cotizacion.exception;

import lombok.Getter;

@Getter
public class CustomException extends RuntimeException {

    private final Integer statusCode;

    public CustomException(String message, Integer statusCode) {
        super(message);
        this.statusCode = statusCode;
    }
}
