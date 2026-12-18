package com.jorjanie.gastos.persistence;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.jorjanie.gastos.model.Gasto;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class GastoPersistence {
    private final static String FILE_PATH = "gastos.json";
    private final static Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static void saveGastos(List<Gasto> gastos){
        try(Writer writer = new FileWriter(FILE_PATH)){
            gson.toJson(gastos,writer);
        }catch (IOException e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static List<Gasto> loadGastos(){
        File file = new File(FILE_PATH);
        if(!file.exists()){
            return new ArrayList<>();
        }

        try(Reader reader = new FileReader(FILE_PATH)){
            Type listType = new TypeToken<List<Gasto>>(){}.getType();
            List<Gasto> gastos = gson.fromJson(reader,listType);
            return gastos == null ? new ArrayList<>() : gastos;
        }catch (IOException e){
            return new ArrayList<>();
        }
    }

}
