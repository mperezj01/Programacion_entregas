/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio14_t4_multiplos3;
import java.util.Scanner;

/**
 *
 * @author hate_
 */
public class Ejercicio14_t4_multiplos3 {

    /**
     * @param args the command line arguments
     */
    
    public static int pedirNumero(){//Declaro un método para pedir el número al usuario
        int num;
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduzca un número mayor que 1: ");
        num = entrada.nextInt();
        return num;//Devuelvo el número al main
    }
    public static boolean comprobarNumero(int num){//Otro método para comprobar si el número es correcto
        boolean correcto = true;
        if(num<=1){
            System.out.println("Error: el número debe ser mayor que 1");
            correcto = false;
        }
        return correcto;//Devuelvo un booleano de si el número es correcto o no
    }
    public static void calcularResultado(int num){//Otro método para el cálculo y la impresión del resultado
        int i = 0;
        int contador = 0;
        for(i=1;i<=num;i++){//Declaro un bucle que va desde el 1 hasta el input del usuario
            if(i%3==0){//Si es divisible entre 3 lo imprimo y subo el contador
                System.out.println(i);
                contador++;
            }
        }
        System.out.println("Total de números impresos: "+contador);
    }
    public static void main(String[] args) {
        int num = pedirNumero();
        boolean numCorrecto = comprobarNumero(num);//Asigno las variables de los return de otros métodos, y envío variables
        while(!numCorrecto){//Mientras el número sea incorrecto, volverá a pedir y actualizar el número y hacer la comprobación
            num = pedirNumero();
            numCorrecto = comprobarNumero(num);
        }
        calcularResultado(num);//Una vez el número es correcto, llamo al método y le envío la variable correcta
        
        // TODO code application logic here
    }
    
}
