/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javacsv;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author M. Tovar
 */
public class SistemaProductos {
    private static final String CARPETA_DB = "db_sistema";
    private static final String ARCHIVO_CSV = CARPETA_DB + "/reporte prodcuto.csv";
    
    //metodo que crea la caprta y archivo
    public static void crearCarpetaSiNoExiste() throws IOException {
        Path carpeta = Paths.get(CARPETA_DB);
        if (!Files.exists(carpeta)) {
            Files.createDirectory(carpeta);
            System.out.println("carpeta creada: " + carpeta.toAbsolutePath());
        } else {
            System.out.println("la carpeta ya existe: " + carpeta.toAbsolutePath());
        } 
    }
    
    
    
    //fase 1: exportar lista de prodctos a csv usando nio
         public static void exportarProductosNIO(List<Producto> productos) throws IOException {
         List<String> lineas = new ArrayList<>();
        lineas.add("ID,Nombre,Precio");   
        for (Producto p : productos) {
            lineas.add(p.toCSV());   
        }
         Path archivo = Paths.get(ARCHIVO_CSV);
        Files.write(archivo, lineas, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        System.out.println("archivo exportado: " + archivo.toAbsolutePath());
    }
         
       
         
         //Fase
         public static List<Producto> importarProductosIO() throws IOException {
        List<Producto> productos = new ArrayList<>();
        Path archivo = Paths.get(ARCHIVO_CSV);

        if (!Files.exists(archivo)) {
            System.err.println("el archivo no existe, jecuta primero la exportación.");
            return productos;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(archivo.toFile()))) {
            String linea;
            boolean primeraLinea = true;
            while ((linea = br.readLine()) != null) {
                if (primeraLinea && linea.startsWith("ID,Nombre")) {
                    primeraLinea = false;
                    continue;  
                }
                Producto p = Producto.fromCSV(linea);
                if (p != null) {
                    productos.add(p);
                }
            }
        }
        return productos;
    }
         public static void mostrarProductos(List<Producto> productos) {
        if (productos.isEmpty()) {
            System.out.println("No hay productos para mostrar.");
            return;
        }
        System.out.println("LISTA DE PRODUCTOS");
        for (Producto p : productos) {
            System.out.println(p);
        }
         }

        
        public static void main(String[] args) {
        try {
            List<Producto> productos = Arrays.asList(
                new Producto(1, "Laptop", 750.99),
                new Producto(2, "Mouse", 15.50),
                new Producto(3, "Teclado", 45.00)
            );
            
             exportarProductosNIO(productos);
             List<Producto> importados = importarProductosIO();
            mostrarProductos(importados);

        } catch (IOException e) {
            System.err.println("error de E/S: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
        
