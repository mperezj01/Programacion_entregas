/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio12tema5;

import java.util.Scanner;

/**
 *
 * @author hate_
 */
public class Test {
    
    public static double pedirCateto(){//Un método para pedirle al usuario los catetos
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduzca la longitud del cateto: ");
        double cateto = entrada.nextDouble();
        return cateto;
    }
    
    public static double calcularHipotenusa(double c1, double c2){//Un método para realizar el cálculo de la hipotenusa
        double hipotenusa = Math.sqrt(Math.pow(c1, 2) + Math.pow(c2, 2));
        return hipotenusa;
    }
    
    public static void mostrarResultado(double c1, double c2, double hip){//Otro método para mostrar el resultado
        System.out.println("La hipotenusa de los catetos de longitud "+c1+" y "+c2+" es igual a "+hip);
    }
    
    public static void main(String[] args) {
        double hipotenusa;
        
        //Creamos el objeto y asignamos las entradas mediante el constructor
        Triangulo t1 = new Triangulo(pedirCateto(), pedirCateto());
        
        //Pasamos los catetos al método que calcula la hipotenusa y recogemos la hipotenusa
        hipotenusa = calcularHipotenusa(t1.getCateto1(), t1.getCateto2());
        
        //Le pasamos los datos al método mostrarResultado
        mostrarResultado(t1.getCateto1(), t1.getCateto2(), hipotenusa);
        
    }
    
}
