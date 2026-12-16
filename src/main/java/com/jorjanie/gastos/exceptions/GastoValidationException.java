package com.jorjanie.gastos.exceptions;

import java.util.List;
import java.util.Map;

public class GastoValidationException extends GastoException {
    private final Map<String, String> errores;

    public GastoValidationException(Map<String, String> errores) {
        super(String.join(", ", errores.values()));
        this.errores = errores;
    }

    public Map<String,String> getErrores() {
        return errores;
    }
}
