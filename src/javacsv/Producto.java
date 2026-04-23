/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javacsv;

/**
 *
 * @author M. Tovar
 */
public class Producto {
    private int id;
    private String nombre;
    private double precio;

    public Producto(int id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }
    
    public String toCSV(){
        return id +"_" + nombre + "_" + precio;
    }
    
    public static Producto fromCSV(String linea){
        String[] partes = linea.split(",");
        if(partes.length ==3){
            try{
                int id = Integer.parseInt(partes[0]);
                String nombre = partes[1];
                double precio = Double.parseDouble(partes[2]);
                return new Producto(id, nombre, precio);
            }catch (NumberFormatException e){
                System.out.println("Error al leer la linea" + linea);
            }
        }
        return null;
        
        
        
    }
    
    
    
    
    
    @Override
    public String toString() {
        return String.format("ID: %d | Nombre: %s | Precio: $%.2f", id, nombre, precio);
    }
    
    
    
    
}
