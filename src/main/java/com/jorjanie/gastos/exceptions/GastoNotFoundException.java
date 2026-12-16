package com.jorjanie.gastos.exceptions;

public class GastoNotFoundException extends GastoException {
    private int id;
    public GastoNotFoundException(String message, int id) {
        super(message);
        this.id = id;
    }
    public int getId(){
        return id;
    }
}
