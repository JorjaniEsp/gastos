package com.jorjanie.gastos.exceptions;

public class GastoNotFoundException extends RuntimeException {
    public GastoNotFoundException(String message) {
        super(message);
    }
}
