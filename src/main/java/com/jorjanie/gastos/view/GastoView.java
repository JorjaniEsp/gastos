package com.jorjanie.gastos.view;

import com.jorjanie.gastos.controller.GastoController;

import java.util.Scanner;

public class GastoView {
    private final GastoController gastoController;
    private final Scanner scanner;


    public GastoView(GastoController gastoController) {
        this.gastoController = gastoController;
        this.scanner = new Scanner(System.in);
    }

    public void showMenu() {
        while (true) {
            System.out.println("\n " + ConsoleColor.GREEN +"Gestion de Gastos" + ConsoleColor.RESET);
            System.out.println("1. Registrar Gasto");
            System.out.println("2. Listar Gastos");
            System.out.println("3. Buscar Gasto por ID");
            System.out.println("4. Editar Gasto");
            System.out.println("5. Eliminar Gasto");
            System.out.println("6. Ver Reportes");
            System.out.println("7. Salir");

            String option = scanner.nextLine().trim();

            switch (option) {
                case "1":
                    break;
                case "2":
                    break;
                case "3":
                    break;
                case "4":
                    break;
                case "5":
                    break;
                case "6":
                    showSubMenuReports();
                    break;
                case "7":
                    System.out.println(ConsoleColor.BLUE +"Saliendo del sitema..." + ConsoleColor.RESET);
                    return;
                default:
                    System.out.println(ConsoleColor.RED + "Seleccion incorrecta" + ConsoleColor.RESET);
            }
        }
    }

    private void showSubMenuReports() {
        System.out.println("\n"+ ConsoleColor.CIAN +"Reportes" + ConsoleColor.RESET);
        System.out.println("1. Total gastado");
        System.out.println("2. Total por categoria");
        System.out.println("3. Top 3 gastos mas altos");
        System.out.println("4. Gastos mayores a un monto");
        System.out.println("5. Buscar por descripcion");
        System.out.println("6. Promedio por categoria");
        System.out.println("7. Volver");

        String option = scanner.nextLine().trim();

        switch (option) {
            case "1":
                break;
            case "2":
                break;
            case "3":
                break;
            case "4":
                break;
            case "5":
                break;
            case "6":
                break;
            case "7":
                System.out.println(ConsoleColor.CIAN +"Volviendo al menu principal" + ConsoleColor.RESET);
                break;
            default:
                System.out.println(ConsoleColor.RED + "Seleccion incorrecta." + ConsoleColor.RESET);
        }
    }

}

