package com.jorjanie.gastos.service;

import com.jorjanie.gastos.exceptions.GastoException;
import com.jorjanie.gastos.exceptions.GastoNotFoundException;
import com.jorjanie.gastos.exceptions.GastoValidationException;
import com.jorjanie.gastos.model.Categoria;
import com.jorjanie.gastos.model.Gasto;
import com.jorjanie.gastos.reposritory.Repository;

import java.util.*;
import java.util.stream.Collectors;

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
        return repository.findByID(id)
                .orElseThrow(() -> new GastoNotFoundException("No existe un gasto con ese ID", id));
    }

    public void editGasto(int id, String descripcion, double monto, Categoria categoria) throws GastoException {
        Gasto oldGasto = findById(id);
        Map<String, String> errores = validateGasto(descripcion,monto,categoria);
        if(!errores.isEmpty()){
            throw new GastoValidationException(errores);
        }
        Gasto gastoActualizado = new Gasto(oldGasto.id(), descripcion, monto, categoria);
        repository.update(id,gastoActualizado);
    }

    public Gasto removeGasto(int id) throws GastoException {
        Gasto gasto = findById(id);
        return repository.remove(gasto.id());
    }

    public double totalGastado(){
        return repository.getAll().stream()
                .mapToDouble(Gasto::monto)
                .sum();
    }

    public Map<Categoria, Double> totalPorCategoria(){
        return repository.getAll().stream()
                .collect(Collectors.toMap(
                        Gasto::categoria,
                        Gasto::monto,
                        Double::sum
                ));
    }

    public List<Gasto> top3gastos(){
        return repository.getAll().stream()
                .sorted(Comparator.comparing(Gasto::monto).reversed())
                .limit(3)
                .toList();
    }

    public List<Gasto> gastosMayoresA(double monto){
        return repository.getAll().stream()
                .filter(g -> g.monto() > monto)
                .toList();
    }

    public List<Gasto> findByDescripcion(String texto){
        String buscado = texto.trim().toLowerCase();
        return repository.getAll().stream()
                .filter(g -> g.descripcion().toLowerCase().contains(buscado))
                .toList();
    }

    public Map<Categoria, Double> promedioPorCategoria(){
        return repository.getAll().stream()
                .collect(Collectors.groupingBy(
                        Gasto::categoria,
                        Collectors.averagingDouble(Gasto::monto)
                ));
    }

    private Map<String, String> validateGasto(String descripcion, double monto, Categoria categoria) {
        Map<String, String> errores = new LinkedHashMap<>();
        if (descripcion == null || descripcion.isBlank()) errores.put("descripcion", "No puede estar vacía");
        if (monto <= 0) errores.put("monto", "Debe ser mayor que 0");
        if (categoria == null) errores.put("categoria", "Debe elegir una categoría");
        return errores;
    }
}
