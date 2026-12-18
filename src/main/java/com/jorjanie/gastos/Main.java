package com.jorjanie.gastos;


import com.jorjanie.gastos.controller.GastoController;
import com.jorjanie.gastos.reposritory.GastosRepository;
import com.jorjanie.gastos.service.GastoService;
import com.jorjanie.gastos.view.GastoView;

public class Main {
    public static void main(String[] args) {
        GastosRepository repository = new GastosRepository();
        GastoService service = new GastoService(repository);
        GastoController controller = new GastoController(service);
        GastoView view = new GastoView(controller);
        view.showMenu();
    }
}
