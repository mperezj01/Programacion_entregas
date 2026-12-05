/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio24tema5;

/**
 *
 * @author alumno
 */
public class Producto {
    
    //Atributos
    private String fechaCaducidad;
    private int numeroLote;
    
    //Getters y setters
    public void setFechaCaducidad(String fc){
        fechaCaducidad = fc;
    }
    public String getFechaCaducidad(){
        return fechaCaducidad;
    }
    
    public void setNumeroLote(int numL){
        numeroLote = numL;
    }
    public int getNumeroLote(){
        return numeroLote;
    }
    
    //Constructores
    public Producto(){
        fechaCaducidad = "";
        numeroLote = 0;
    }
    public Producto(String fc, int numL){
        fechaCaducidad = fc;
        numeroLote = numL;
    }
    
    //Métodos mostrar y toString
    public void mostrarProducto(){
        System.out.println("Fecha de caducidad: "+fechaCaducidad);
        System.out.println("Número de lote: "+numeroLote);
    }
    
    @Override
    public String toString(){
        return "Fecha de caducidad "+fechaCaducidad
                +" número de lote: "+numeroLote;
    }
}
