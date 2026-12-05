/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio25tema5;

/**
 *
 * @author jatep
 */
public class Ordenador {
    
    //Atributos
    private String cantidadRAM;
    private int capacidadDisco;
    private String modeloProcesador;
    private String modeloGrafica;
    private float precio;
    
    //Getters y setters
    public void setCantidadRAM(String ram){
        cantidadRAM = ram;
    }
    public String getCantidadRAM(){
        return cantidadRAM;
    }
    
    public void setCapacidadDisco(int disco){
        capacidadDisco = disco;
    }
    public int getCapacidadDisco(){
        return capacidadDisco;
    }
    
    public void setModeloProcesador(String cpu){
        modeloProcesador = cpu;
    }
    public String getModeloProcesador(){
        return modeloProcesador;
    }
    
    public void setModeloGrafica(String gpu){
        modeloGrafica = gpu;
    }
    public String getModeloGrafica(){
        return modeloGrafica;
    }
    
    public void setPrecio(float p){
        precio = p;
    }
    public float getPrecio(){
        return precio;
    }
    
    //Constructores
    public Ordenador(){
    cantidadRAM = "";
    capacidadDisco = 0;
    modeloProcesador = "";
    modeloGrafica = "";
    precio = 0f;
    }
    
    public Ordenador(String ram, int disco, String cpu, String gpu, float p){
    cantidadRAM = ram;
    capacidadDisco = disco;
    modeloProcesador = cpu;
    modeloGrafica = gpu;
    precio = p;
    }
    
    //Método mostrar
    public void mostrarOrdenador(){
        System.out.println("Cantidad de memoria RAM: "+cantidadRAM);
        System.out.println("Capacidad del disco duro: "+capacidadDisco);
        System.out.println("Modelo de procesador: "+modeloProcesador);
        System.out.println("Modelo de tarjeta gráfica: "+modeloGrafica);
        System.out.println("Precio: "+precio);
    }
    
}
