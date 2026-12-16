package com.jorjanie.gastos.service;

import com.jorjanie.gastos.exceptions.GastoException;
import com.jorjanie.gastos.exceptions.GastoNotFoundException;
import com.jorjanie.gastos.exceptions.GastoValidationException;
import com.jorjanie.gastos.model.Categoria;
import com.jorjanie.gastos.model.Gasto;
import com.jorjanie.gastos.reposritory.Repository;

import java.util.*;

public class GastoService {
    private final Repository<Gasto, Integer> repository;

    public GastoService(Repository<Gasto, Integer> repository){
        this.repository = repository;
    }

    public void createGasto(String descripcion, double monto, Categoria categoria) throws GastoValidationException {
        Map<String,String> errores = validateGasto(descripcion, monto, categoria);
        if (!errores.isEmpty()){
            throw new GastoValidationException(errores);
        }
        repository.add(new Gasto(null,descripcion,monto,categoria));
    }

    public List<Gasto> getAllGasto(){
        return repository.getAll();
    }

    public Gasto findById(int id) throws GastoException {
        Optional<Gasto> gasto = repository.findByID(id);
        if(gasto.isEmpty()){
            throw new GastoNotFoundException("No existe un gasto con es ID",id);
        }
        return gasto.get();
    }

    public void editGasto(int id, String descripcion, double monto, Categoria categoria) throws GastoException {
        Map<String, String> erores = validateGasto(descripcion,monto,categoria);
        if(!erores.isEmpty()){
            throw new GastoValidationException(erores);
        }
        Gasto gastoActualizado = new Gasto(id, descripcion, monto, categoria);
        repository.update(id,gastoActualizado);
    }

    private boolean validateDescripcion(String descripcion){
        if(descripcion == null || descripcion.isBlank()){
           return false;
        }
        return true;
    }

    private boolean validateMonto(double monto){
        return monto > 0;
    }

    private Map<String, String> validateGasto(String descripcion, double monto, Categoria categoria) {
        Map<String, String> errores = new LinkedHashMap<>();
        if (descripcion == null || descripcion.isBlank()) errores.put("descripcion", "No puede estar vacía");
        if (monto <= 0) errores.put("monto", "Debe ser mayor que 0");
        if (categoria == null) errores.put("categoria", "Debe elegir una categoría");
        return errores;
    }
}
