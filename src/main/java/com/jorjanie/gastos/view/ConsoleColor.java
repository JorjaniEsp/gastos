package com.jorjanie.gastos.view;

public final class ConsoleColor {
    final static String RED = "\u001B[31m";
    final static String GREEN = "\u001B[32m";
    final static String YELLOW = "\u001B[33m";
    final static String BLUE = "\u001B[34m";
    final static String PURPLE = "\u001B[35m";
    final static String CIAN = "\u001B[36m";
    final static String RESET = "\u001B[0m";

    private ConsoleColor(){}

    static String color(String message, String color){
        return color + message + RESET;
    }

    static void prueba(){
        System.out.println(ConsoleColor.BLUE+"Hola"+ConsoleColor.RESET);
        System.out.println(ConsoleColor.CIAN+"Hola"+ConsoleColor.RESET);
        System.out.println(ConsoleColor.GREEN+"Hola"+ConsoleColor.RESET);
        System.out.println(ConsoleColor.PURPLE+"Hola"+ConsoleColor.RESET);
        System.out.println(ConsoleColor.RED+"Hola"+ConsoleColor.RESET);
        System.out.println(ConsoleColor.YELLOW+"Hola"+ConsoleColor.RESET);
    }

    public static void main(String[] args) {
        prueba();
    }
}
