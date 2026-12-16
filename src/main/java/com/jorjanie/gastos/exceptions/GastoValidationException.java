package com.jorjanie.gastos.exceptions;

import java.util.List;

public class GastoValidationException extends GastoException {
    private final List<String> errores;

    public GastoValidationException(List<String> errores) {
        super(String.join(", ", errores));
        this.errores = errores;
    }

    public List<String> getErrores() {
        return errores;
    }
}
