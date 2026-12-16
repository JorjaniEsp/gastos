package com.jorjanie.gastos.reposritory;

import com.jorjanie.gastos.exceptions.GastoException;
import com.jorjanie.gastos.model.Gasto;
import com.jorjanie.gastos.persistence.GastoPersistence;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class GastosRepository implements Repository<Gasto, Integer> {
    private int lastId;
    private final List<Gasto> gastos;

    public GastosRepository(){
        gastos = GastoPersistence.loadGastos();
        this.lastId = loadId();
    }

    @Override
    public void add(Gasto gasto) {
        Gasto gastoConId = new Gasto(nextID(), gasto.descripcion(), gasto.monto(), gasto.categoria());
        gastos.add(gastoConId);
        GastoPersistence.saveGastos(gastos);
    }

    @Override
    public Optional<Gasto> findByID(Integer id) {
        return gastos.stream()
                .filter( g -> g.id().equals(id))
                .findFirst();
    }

    @Override
    public void update(Integer idOldGasto, Gasto gasto) throws GastoException {
        boolean removido = gastos.removeIf( g -> g.id().equals(idOldGasto));
        if(!removido) {
            throw new GastoException("El gasto no se encuentra");
        }
        gastos.add(gasto);
        GastoPersistence.saveGastos(gastos);
    }

    @Override
    public List<Gasto> getAll() {
        return new ArrayList<>(gastos);
    }

    @Override
    public Gasto remove(Integer id) throws GastoException {
        Optional<Gasto> gasto = findByID(id);
        if (gasto.isEmpty()){
            throw new GastoException("No existe ese gasto");
        }
        Gasto gastoRemovido= gastos.remove(getIndexGasto(gasto.get()));
        GastoPersistence.saveGastos(gastos);
        return gastoRemovido;
    }


    private int loadId(){
        return gastos.stream()
                .map(Gasto::id)
                .max(Integer::compareTo)
                .orElse(0);
    }

    private int nextID(){
        return ++lastId;
    }

    private int getIndexGasto(Gasto gasto){
        return gastos.indexOf(gasto);
    }
}
