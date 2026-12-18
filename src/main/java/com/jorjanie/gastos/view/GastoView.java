package com.jorjanie.gastos.view;

import com.jorjanie.gastos.controller.GastoController;
import com.jorjanie.gastos.exceptions.GastoException;
import com.jorjanie.gastos.exceptions.GastoValidationException;
import com.jorjanie.gastos.model.Categoria;
import com.jorjanie.gastos.model.Gasto;

import static com.jorjanie.gastos.view.ConsoleColor.*;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;

public class GastoView {
    private final GastoController controller;
    private final Scanner scanner;


    public GastoView(GastoController controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
    }

    public void showMenu() {
        while (true) {
            System.out.println(color("\n Gestion de Gastos", GREEN));
            System.out.println("1. Registrar Gasto");
            System.out.println("2. Listar Gastos");
            System.out.println("3. Buscar Gasto por ID");
            System.out.println("4. Buscar por descripcion");
            System.out.println("5. Editar Gasto");
            System.out.println("6. Eliminar Gasto");
            System.out.println("7. Ver Reportes");
            System.out.println("8. Salir");
            System.out.print(":  ");

            String option = scanner.nextLine().trim();

            switch (option) {
                case "1":
                    registrar();
                    break;
                case "2":
                    verGastos();
                    break;
                case "3":
                    buscarGastoPorId();
                    break;
                case "4":
                    buscarGastoPorDescripcion();
                    break;
                case "5":
                    editar();
                    break;
                case "6":
                    eliminarGasto();
                    break;
                case "7":
                    showSubMenuReports();
                    break;
                case "8":
                    System.out.println(color("Saliendo del sitema...", CIAN));
                    return;
                default:
                    System.out.println(color("Seleccion incorrecta" , RED));
            }
        }
    }

    private void showSubMenuReports() {
        while (true) {
            System.out.println(color("\n Reportes", CIAN));
            System.out.println("1. Total gastado");
            System.out.println("2. Total por categoria");
            System.out.println("3. Top 3 gastos mas altos");
            System.out.println("4. Gastos mayores a un monto");
            System.out.println("5. Promedio por categoria");
            System.out.println("6. Ver reporte completo");
            System.out.println("7. Volver al menu anterior");
            System.out.print(" : ");

            String option = scanner.nextLine().trim();
            switch (option) {
                case "1":
                    verTotalGastado();
                    break;
                case "2":
                    verTotalCategoria();
                    break;
                case "3":
                    top3Gasto();
                    break;
                case "4":
                    verMayoresA();
                    break;
                case "5":
                    promedioPorCategoria();
                    break;
                case "6":
                    reporteGeneral();
                    break;
                case "7":
                    System.out.println(color("Volviendo al menu principal", CIAN));
                    return;
                default:
                    System.out.println(color("Seleccion incorrecta.", RED));
            }
        }
    }

    private void registrar(){
        String descripcion = pedir("Ingrese la descripcion: ", String::trim);
        double monto = pedir("Ingrese el monto: ", Double::parseDouble);
        Categoria categoria = pedir(
                "Ingrese la categoria: (COMIDA, TRANSPORTE, ESTUDIO, OCIO, SERVICIOS): ",
                t -> Categoria.valueOf(t.toUpperCase().trim())
        );

        try {
            controller.createGasto(descripcion,monto,categoria);
            System.out.println(color("Gasto resgistrado exitosamente.", RESET));
        } catch (GastoValidationException e) {
            e.getErrores().forEach(
                    (k,v) -> System.out.println("Error(" + k +"): " + v)
            );
        }
    }

    private void verGastos(){
        List<Gasto> gastos = controller.getAll();
        if (gastos.isEmpty()){
            System.out.println(color("Aun no hay gastos registrados.", YELLOW));
            return;
        }
        gastos.forEach( g -> System.out.println(prettyGasto(g)));
    }

    private void buscarGastoPorId(){
       int id = pedir(color("Ingrese el id del gasto a buscar: ", GREEN), Integer::parseInt);
       try {
           Gasto gasto = controller.findById(id);
           System.out.println(prettyGasto(gasto));
       } catch (GastoException e) {
           System.out.println(color(e.getMessage(), RED));
       }
    }

    private void buscarGastoPorDescripcion(){
        String desc = pedir(color("Ingrese la descrion del gasto a buscar: ", GREEN), String::valueOf);
        List<Gasto> gastos = controller.findByDescripcion(desc);
        if(gastos.isEmpty()){
            System.out.println("No hay gastos con esa descripcion");
            return;
        }
        System.out.println(color("Los gastos que coinciden con la descripcion" + desc + "\n", YELLOW));
        gastos.forEach( g -> System.out.println(prettyGasto(g)));
    }

    private void editar(){
        int id = pedir("Ingrese el id del gasto: ", Integer::parseInt);
        try {
            Gasto gasto = controller.findById(id);
            System.out.println(color("Presione enter si no desea cambiar algun campo.. ", YELLOW));

            String descripcion = pedir(
                    "Descripcion actual: " + gasto.descripcion() + "\n Ingrese la nueva descripcion:\n ", s -> s.isBlank() ? gasto.descripcion() : s);

            double monto = pedir(
                    "Monto actual: " + gasto.monto() + "\n Ingrese el nuevo monto:\n "
                    ,s -> s.isBlank() ? gasto.monto() : Double.parseDouble(s)
            );

            Categoria categoria = pedir(
                    "Categoria actual: " + gasto.categoria() + "\n Ingrese la nueva categoria(COMIDA, TRANSPORTE, ESTUDIO, OCIO, SERVICIOS):\n "
                    ,s -> s.isBlank() ? gasto.categoria() : Categoria.valueOf(s.toUpperCase())
            );

            controller.updateGasto(gasto.id(),descripcion,monto,categoria);
            System.out.println(color("Gasto actualizado correctamente", GREEN));

        } catch (GastoException e) {
            System.out.println(e.getMessage());
        }


    }

    private void eliminarGasto(){
        int id = pedir("Ingrese el id del gasto a eliminar: ", Integer::parseInt);
        try {
            Gasto gasto = controller.findById(id);
            System.out.println(color("El gastos a eliminar: \n" + prettyGasto(gasto), YELLOW));
            boolean correcto = pedir("Si es correcto ingrese S, si es correcto, N si no lo es:"
                    , s -> s.equalsIgnoreCase("s"));

            if(correcto) {
                controller.removeGasto(gasto.id());
                System.out.println(color("Gasto eliminado correctamente...", YELLOW));
                return;
            }

            boolean continua = pedir("Ingrese s si desea volver a intentar o N si desea volver al menu principal", s -> s.equalsIgnoreCase("s"));

            if (continua) {
                eliminarGasto();
            }

        } catch (GastoException e) {
            System.out.println(color(e.getMessage(), RED));
        }
    }

    private void verMayoresA(){
        double monto = pedir("Ingrese el monto minimo de los gastos a ver", Double::parseDouble);
        List<Gasto> resultado = controller.gastosMayoresA(monto);
        if (resultado.isEmpty()){
            System.out.println("No hay gastos que superen ese monto.");
            return;
        }
        System.out.println(color("Gastos mayores a " + monto +"\nn", YELLOW ));
        resultado.forEach(g -> System.out.println(prettyGasto(g)));
    }

    private void verTotalGastado(){
        double totalGastado = controller.totalGastado();
        System.out.println("El total gastado es de: $ " + colorMonto(totalGastado));
    }

    private void verTotalCategoria(){
        Map<Categoria,Double> categriaTotal = controller.totalPorCategoria();
        if (categriaTotal.isEmpty()){
            System.out.println("Aun no hay gastos registrados");
            return;
        }
        System.out.println(color("Total gastado por categoria", YELLOW));
        categriaTotal.forEach(
                (k,m) -> System.out.println( k + " : " + colorMonto(m))
        );
    }

    private void top3Gasto(){
        List<Gasto> gastos = controller.top3gastos();
        if(gastos.isEmpty()){
            System.out.println("Aun no hay gastos registrados");
            return;
        }
        System.out.println(color("Gastos mas caros:", YELLOW));
        gastos.forEach(g -> System.out.println(prettyGasto(g)));
    }

    private void promedioPorCategoria(){
        Map<Categoria,Double> categorias = controller.promedioPorCategoria();

        if(categorias.isEmpty()){
            System.out.println("No hay gastos registrado para realizar el calculo");
            return;
        }

        System.out.println(color("Promedio por categorias", YELLOW));
        categorias.forEach(
                (c,m) -> System.out.println( c + ": " + colorMonto(m))
        );
        System.out.println(color("Si una categoria no se vizualiza es por que no hay gastos en dicha categoria", YELLOW));
    }


    private void reporteGeneral(){
        System.out.println("----------------------------");
        verTotalGastado();
        verTotalCategoria();
        top3Gasto();
        promedioPorCategoria();
        System.out.println("----------------------------");
    }

    private String prettyGasto(Gasto gasto){
        return "Gasto ID: " + color(gasto.id().toString(), CIAN) + "\n"
                + "Descripcion: " + gasto.descripcion() + "\n"
                + "Monto: " + colorMonto(gasto.monto()) + "\n"
                + "Categoria: " + gasto.categoria() + "\n";
    }

    private String colorMonto(double monto) {
        return color(String.valueOf(monto), monto > 1500.0 ? RED :
                monto > 750.0 ? YELLOW : GREEN);
    }

    private <T> T pedir(String mensaje, Function<String, T> conversor) {
        while (true) {
            System.out.print(color(mensaje, CIAN));
            String entrada = scanner.nextLine().trim();
            try {
                return conversor.apply(entrada);
            } catch (Exception e) {
                System.out.println(color("Valor inválido, intenta de nuevo", RED));
            }
        }
    }
}

