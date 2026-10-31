/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio26_t4_primos;
import java.util.Scanner;

/**
 *
 * @author hate_
 */
public class Ejercicio26_t4_primos {

    /**
     * @param args the command line arguments
     */
    
    public static int pedirNumero(){//Declaro un método para pedir el número al usuario
        int numero;
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduzca un número para averiguar si es primo: ");
        numero = entrada.nextInt();
        return numero;//Devuelvo el número al main
    }
    public static boolean esPrimo(int num){/*Creo el método esPrimo para averiguar si es o no es primo, 
        recogiendo el número del usuario*/
        int i = 2;
        boolean primo = true;//Parto de la base de que sea primo, haré un bucle para determinar si no lo es
        for(i=2;i<num;i++){//El bucle irá desde 2 hasta el número introducido y comprobará si no es primo
            if(num%i==0){
                primo = false;
            }
        }
        return primo;//Devuelvo el booleano primo al main 
    }
    public static void imprimirResultado(boolean primo, int num){/*Declaro otro método para mostrar el resultado, 
        recojo el booleano y el número del main*/
        if(primo){
            System.out.println(num+" es un número primo.");   
        }else{
            System.out.println(num+" no es un número primo.");
        }
        
    }
    public static void main(String[] args) {
        int numero = pedirNumero();//Declaro la variable numero asignándole el valor recibido por el método pedirNumero
        boolean primo = esPrimo(numero);//Declaro la variable primo asignándole el valor recogido por el método esPrimo
        imprimirResultado(primo, numero);//Le envío las variables al método imprimirResultado
        
        // TODO code application logic here
    }
    
}
