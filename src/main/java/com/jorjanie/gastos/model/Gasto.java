package com.jorjanie.gastos.model;

public record Gasto(Integer id, String descripcion, double monto, Categoria categoria) {
    public Gasto {
        if(monto <= 0) throw new IllegalArgumentException("El monto debe ser mayor a 0");
    }

    @Override
    public String toString() {
        return "Gasto\n" +
                "ID: " + id + "\n" +
                "Descripcion: " + descripcion + '\n' +
                "Monto: " + monto + '\n' +
                "Categoria:" + categoria;
    }
}
