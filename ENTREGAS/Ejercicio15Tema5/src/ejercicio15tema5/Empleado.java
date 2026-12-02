/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio15tema5;

/**
 *
 * @author hate_
 */
public class Empleado {
    //Atributos
    private String nombre;
    private int salario;
    private Direccion direccion;
    
    //Getters y setters
    public void setNombre(String n){
        nombre = n;
    }
    public String getNombre(){
        return nombre;
    }
    
    public void setSalario(int s){
        salario = s;
    }
    public int getSalario(){
        return salario;
    }
    
    public void setDireccion(Direccion d){
        direccion = d;
    }
    public Direccion getDireccion(){
        return direccion;
    }
    
    //Constructores
    Empleado(){
        nombre = "";
        salario = 0;
        direccion = new Direccion();
    }
    
    Empleado(String n, int s, Direccion d){
        nombre = n;
        salario = s;
        direccion = d;
    }
    
    //Métodos mostrar
    public void mostrarEmpleado(){
        System.out.println("Nombre: "+nombre);
        System.out.println("Salario: "+salario);
        System.out.println("Dirección: ");
        direccion.mostrarDireccion();
    }
    
    //Método toString
    @Override
    public String toString(){
        return "Empleado{ "
                +"Nombre: "+nombre
                +" salario: "+salario
                +" dirección: "+direccion.toString()+
                " }";
    }
    
}
