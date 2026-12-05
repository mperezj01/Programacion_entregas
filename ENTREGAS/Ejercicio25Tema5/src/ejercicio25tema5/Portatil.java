/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio25tema5;

/**
 *
 * @author jatep
 */
public class Portatil extends Ordenador{
    /*marca, tamaño de
pantalla y peso*/
    
    //Atributos
    private String marca;
    private String tamanioPantalla;
    private float peso;
    
    //Getters y setters
    public void setMarca(String m){
        marca = m;
    }
    public String getMarca(){
        return marca;
    }
    
    public void setTamanioPantalla(String tamPant){
        tamanioPantalla = tamPant;
    }
    public String getTamanioPantalla(){
        return tamanioPantalla;
    }
    
    public void setPeso(float peso){
        this.peso = peso;
    }
    public float getPeso(){
        return this.peso;
    }
    
    //Constructores
    public Portatil(){
        super();
        marca = "";
        tamanioPantalla = "";
        peso = 0f;
    }
    
    public Portatil(String ram, int disco, String cpu, String gpu, float p, String m, String tamPant, float peso){
        super(ram, disco, cpu, gpu, p);
        marca = m;
        tamanioPantalla = tamPant;
        this.peso = peso;
    }
    
    //Método mostrar
    public void mostrarPortatil(){
        mostrarOrdenador();
        System.out.println("Marca: "+marca);
        System.out.println("Tamaño de la pantalla: "+tamanioPantalla);
        System.out.println("Peso: "+peso);
    }
    
}
