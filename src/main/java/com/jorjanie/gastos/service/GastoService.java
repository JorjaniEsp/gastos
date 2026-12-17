package com.jorjanie.gastos.service;

import com.jorjanie.gastos.exceptions.GastoException;
import com.jorjanie.gastos.exceptions.GastoNotFoundException;
import com.jorjanie.gastos.exceptions.GastoValidationException;
import com.jorjanie.gastos.model.Categoria;
import com.jorjanie.gastos.model.Gasto;
import com.jorjanie.gastos.reposritory.Repository;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collector;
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
        Optional<Gasto> gasto = repository.findByID(id);
        if(gasto.isEmpty()){
            throw new GastoNotFoundException("No existe un gasto con es ID",id);
        }
        return gasto.get();
    }

    public void editGasto(int id, String descripcion, double monto, Categoria categoria) throws GastoException {
        Gasto oldGasto = findById(id);
        Map<String, String> erores = validateGasto(descripcion,monto,categoria);
        if(!erores.isEmpty()){
            throw new GastoValidationException(erores);
        }
        Gasto gastoActualizado = new Gasto(oldGasto.id(), descripcion, monto, categoria);
        repository.update(id,gastoActualizado);
    }

    public Gasto removeGasto(int id) throws GastoException {
        return repository.remove(id);
    }

    public double totalGastado(){
        List<Gasto> gastos = repository.getAll();

        if(gastos.isEmpty()){
            return 0.0;
        }

        return gastos.stream()
                .map(Gasto::monto)
                .reduce(0.0, Double::sum);
    }

    public Map<Categoria, Double> totalPorCategoria(){
        List<Gasto> gastos = repository.getAll();

        if(gastos.isEmpty()){
            return new HashMap<>();
        }

        return gastos.stream()
                .collect(Collectors.toMap(
                        Gasto::categoria,
                        Gasto::monto,
                        Double::sum
                ));
    }

    public List<Gasto> top3gastos(){
        List<Gasto> gastos = repository.getAll();

        if(gastos.isEmpty()){
            return new ArrayList<>();
        }

        return gastos.stream()
                .sorted(Comparator.comparing(Gasto::monto).reversed())
                .limit(3)
                .toList();
    }

    public List<Gasto> gastosMayoresA(int monto){
        List<Gasto> gastos = repository.getAll();

        if(gastos.isEmpty()){
            return new ArrayList<>();
        }

        return gastos.stream()
                .filter(g -> g.monto() > monto)
                .toList();
    }

    public List<Gasto> finfByDescripcion(String descripcion){
        List<Gasto> gastos = repository.getAll();

        if(gastos.isEmpty()) {
            return new ArrayList<>();
        }

        Pattern patron = Pattern.compile(
                Pattern.quote(descripcion.trim()),
                Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE
        );

        // 3. Filtrar usando matcher.find() para buscar coincidencia parcial
        return gastos.stream()
                .filter(desc -> {
                    if (desc == null) return false;
                    Matcher matcher = patron.matcher(desc.descripcion());
                    return matcher.find();
                })
                .toList();
    }

    public Map<Categoria, Double> promedioPorCategoria(){
        List<Gasto> gastos = repository.getAll();

        if(gastos.isEmpty()){
            return new HashMap<>();
        }

        return gastos.stream()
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
