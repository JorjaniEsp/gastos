package com.jorjanie.gastos.controller;

import com.jorjanie.gastos.exceptions.GastoException;
import com.jorjanie.gastos.exceptions.GastoValidationException;
import com.jorjanie.gastos.model.Categoria;
import com.jorjanie.gastos.model.Gasto;
import com.jorjanie.gastos.service.GastoService;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GastoController {
    private final GastoService service;

    public GastoController(GastoService service){
        this.service = service;
    }

    public void createGasto(String descripcion, double monto, Categoria categoria) throws GastoValidationException {
        service.createGasto(descripcion, monto, categoria);
    }

    public Gasto findById(int id) throws GastoException {
        return service.findById(id);
    }

    public List<Gasto> getAll(){
        return service.getAllGasto();
    }

    public void updateGasto(int id, String descripcion, double monto, Categoria categoria) throws GastoException {
        service.editGasto(id, descripcion, monto, categoria);
    }

    public Gasto removeGasto(int id) throws GastoException{
        return service.removeGasto(id);
    }

    public double totalGastado(){
        return service.totalGastado();
    }

    public Map<Categoria, Double> totalPorCategoria(){
        return service.totalPorCategoria();
    }

    public List<Gasto> top3gastos(){
        return service.top3gastos();
    }

    public List<Gasto> gastosMayoresA(double monto){
        return service.gastosMayoresA(monto);
    }

    public List<Gasto> findByDescripcion(String texto){
        String buscado = texto.trim().toLowerCase();
        return service.findByDescripcion(texto);
    }

    public Map<Categoria, Double> promedioPorCategoria(){
        return service.promedioPorCategoria();
    }

}
