/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio12tema5;

/**
 *
 * @author hate_
 */
public class Triangulo {
    
    //Atributos
    private double cateto1;
    private double cateto2;
    
    //Getters y setters
    public void setCateto1(double c1){
        cateto1 = c1;
    }
    public double getCateto1(){
        return cateto1;
    }
    
    public void setCateto2(double c2){
        cateto2 = c2;
    }
    public double getCateto2(){
        return cateto2;
    }
    
    //Constructores
    public Triangulo(){
        cateto1 = 0;
        cateto2 = 0;
        
    }
    
    Triangulo(double c1, double c2){
        cateto1 = c1;
        cateto2 = c2;
    }
    
    //Método mostrar
    public void mostrarCatetos(){
        System.out.println("Cateto 1: "+cateto1+" / Cateto 2: "+cateto2);   
    }
    
    
}
