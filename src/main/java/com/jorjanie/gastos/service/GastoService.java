package com.jorjanie.gastos.service;

import com.jorjanie.gastos.exceptions.GastoException;
import com.jorjanie.gastos.exceptions.GastoNotFoundException;
import com.jorjanie.gastos.model.Categoria;
import com.jorjanie.gastos.model.Gasto;
import com.jorjanie.gastos.reposritory.Repository;

import java.util.*;

public class GastoService {
    private final Repository<Gasto, Integer> repository;

    public GastoService(Repository<Gasto, Integer> repository){
        this.repository = repository;
    }

    public List<String> createGasto(String descripcion, double monto, Categoria categoria) {
        List<String> errors = validateGasto(descripcion, monto, categoria);
        if (errors.isEmpty()){
            repository.add(new Gasto(null, descripcion, monto, categoria));
            return new ArrayList<>();
        }
        return errors;
    }

    public List<Gasto> getAllGasto(){
        return repository.getAll();
    }

    public Gasto findById(int id) throws GastoException {
        Optional<Gasto> gasto = repository.findByID(id);
        if(gasto.isEmpty()){
            throw new GastoNotFoundException("No existe un gasto con es ID");
        }
        return gasto.get();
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

    private List<String> validateGasto(String descripcion, double monto, Categoria categoria){
        List<String> errors = new ArrayList<>();
        if(!validateMonto(monto)){
            errors.add("Monto no puede ser menor a 0");
        }
        if(!validateDescripcion(descripcion)){
            errors.add("La descripcion no puede estar vacia");
        }
        if (categoria == null){
            errors.add("La categoria no puede ser vacia");
        }
        return errors;
    }
}
