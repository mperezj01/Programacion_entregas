/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio15tema5;

/**
 *
 * @author hate_
 */
public class Test {
    
    public static void mostrarDireccionEmpleados(Empleado e1, Empleado e2, Empleado e3){
        System.out.println("Empleado 1:");
        e1.mostrarEmpleado();
        
        System.out.println("Empleado 2:");
        e2.mostrarEmpleado();
        
        System.out.println("Empleado 3:");
        e3.mostrarEmpleado();
        
    }
    
    
    public static void main(String[] args) {
        
        //Creamos las direcciones y asignamos los atributos con el constructor parametrizado
        Direccion direccion1 = new Direccion("Avda. Extremadura", 10, "3ºA", "Plasencia");
        Direccion direccion2 = new Direccion("El Pelícano", 3, "1ºB", "Sevilla");
        Direccion direccion3 = new Direccion("Doctor Fleming", 7, "4ºC", "Cáceres");
        
        //Creamos los tres empleados y asignamos los atributos con el constructor parametrizado de nuevo
        Empleado empleado1 = new Empleado("Fulano", 1500, direccion1);
        Empleado empleado2 = new Empleado("Hermenegildo", 1350, direccion2);
        Empleado empleado3 = new Empleado("Menganita", 1650, direccion3);
        
        //Llamamos a la clase mostrarDirecciones y les pasamos los empleados
        mostrarDireccionEmpleados(empleado1, empleado2, empleado3);
    }
    
}
