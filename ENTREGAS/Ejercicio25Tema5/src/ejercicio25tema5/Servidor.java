/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio25tema5;

/**
 *
 * @author jatep
 */
public class Servidor extends Ordenador{
    /*tamaño del monitor,
modelo de teclado y modelo de ratón. */
    
    //Atributos
    private int tamanioMonitor;
    private String modeloTeclado;
    private String modeloRaton;
    
    //Getters y setters
    public void setTamanioMonitor(int tamanioM){
        tamanioMonitor = tamanioM;
    }
    public int getTamanioMonitor(){
        return tamanioMonitor;
    }
    
    public void setModeloTectado(String modeloTec){
        modeloTeclado = modeloTec;
    }
    public String getModeloTeclado(){
        return modeloTeclado;
    }
    
    public void setModeloRaton(String modeloRat){
        modeloRaton = modeloRat;
    }
    public String getModeloRaton(){
        return modeloRaton;
    }
    
    //Constructores
    public Servidor(){
        super();
    tamanioMonitor = 0;
    modeloTeclado = "";
    modeloRaton = "";
    }
    
    public Servidor(String ram, int disco, String cpu, String gpu, float p, int tamanioM, String modeloTec, String modeloRat){
        super(ram, disco, cpu, gpu, p);
    tamanioMonitor = tamanioM;
    modeloTeclado = modeloTec;
    modeloRaton = modeloRat;
    }
    
    //Método mostrar
    public void mostrarServidor(){
        mostrarOrdenador();
        System.out.println("Tamaño del monitor: "+tamanioMonitor);
        System.out.println("Modelo del teclado: "+modeloTeclado);
        System.out.println("Modelo del ratón: "+modeloRaton);
    }
    
    
}
