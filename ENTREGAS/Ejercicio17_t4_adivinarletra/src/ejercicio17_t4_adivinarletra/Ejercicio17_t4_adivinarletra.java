/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio17_t4_adivinarletra;

import java.util.Scanner;

/**
 *
 * @author hate_
 */
public class Ejercicio17_t4_adivinarletra {

    /**
     * @param args the command line arguments
     */
    
    public static int pedirLetra(){//Creo un método para devolver la letra como int en ASCII
        char letra;
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduzca una letra para adivinar");
        letra = entrada.nextLine().charAt(0);//Cojo el primer valor del char, por si introduce dos
        int asciiLetra = (int) letra;//Casting explícito para pasar el char a int
        
        return asciiLetra;//Devuelvo al main
    }
    
    public static int generarLetra(){//Otro método para generar la letra aleatoria
        double letraAleatoria = (Math.random()*26)+97;//(122-97+1)+97
        int aleatoriaAscii = (int)letraAleatoria;//Casting explícito de double a int
        return aleatoriaAscii;
    }
    
    public static boolean comprobarAcierto(int letraUsuario, int letraAleatoria){//Método nuevo al que le paso los datos
        boolean acierto = false;//Declaro el booleano como false de base
        if(letraUsuario==letraAleatoria){
            System.out.println("Enhorabuena! Has acertado la letra!");
            acierto=true;
        }else if(letraUsuario<letraAleatoria){
            System.out.println("Tu letra es menor que la generada");
        }else if(letraUsuario>letraAleatoria){
            System.out.println("Tu letra es mayor que la generada");
        }
        return acierto;//Devuelvo el booleano, que siempre será false a no ser que acierte
    }
    
    
    public static void main(String[] args) {
        int contador=1;//Declaro la variable contador con valor 1 porque habrá mínimo un intento
        int letraUsuario = pedirLetra();
        int letraAleatoria = generarLetra();
        boolean acierto = comprobarAcierto(letraUsuario, letraAleatoria);//Asigno las variables desde y hacia los métodos
        
        while(!acierto){//Inicio el bucle while mientras el booleano acierto sea false, puede acertar a la primera
            letraUsuario = pedirLetra();
            acierto = comprobarAcierto(letraUsuario, letraAleatoria);
            contador++;
        }//Actualizo dentro del bucle la letraUsuario y el booleano acierto
        System.out.println("Numero de intentos: "+contador);
        
        // TODO code application logic here
    }
    
}
