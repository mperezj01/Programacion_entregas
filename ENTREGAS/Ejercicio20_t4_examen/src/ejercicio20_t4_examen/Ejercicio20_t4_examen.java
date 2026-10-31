/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio20_t4_examen;
import java.util.Scanner;

/**
 *
 * @author hate_
 */
public class Ejercicio20_t4_examen {
    public static final String CAPITAL = "Madrid";
    public static final String DESCUBRIMIENTO = "Colón";

    /**
     * @param args the command line arguments
     */
    
    public static int pedirRespuesta1(int nota){//Creo el método para la primera pregunta
        String respuesta1;
        Scanner entrada = new Scanner(System.in);
        System.out.println("EXAMEN DE CULTURA GENERAL");
        System.out.println("1a PREGUNTA: ¿Cuál es la capital de España?");
        respuesta1 = entrada.nextLine();
        if(respuesta1.equals(CAPITAL)){//Si la respuesta es igual a la constante declarada está correcta y sumará 5 puntos a la nota
            System.out.println("Muy bien, respuesta correcta.");
            nota=nota+5;
        }else{
            System.out.println("No es correcto. La respuesta es "+CAPITAL);//Si no es correcta le daré la solución
        }
        return nota;//Devuelvo la nota
    }
    public static int pedirRespuesta2(int nota){//Otro método para la segunda pregunta
        String respuesta2;
        Scanner entrada = new Scanner(System.in);
        System.out.println("2a PREGUNTA: ¿Quién descubrió América?");
        respuesta2 = entrada.nextLine();
        if(respuesta2.equals(DESCUBRIMIENTO)){
            System.out.println("Muy bien, respuesta correcta.");
            nota=nota+5;
        }else{
            System.out.println("No es correcto. La respuesta es "+DESCUBRIMIENTO);
        }
        return nota;
    }
    public static void resultadoExamen(int nota){//Un último método para ver el resultado del examen
        System.out.println("Nota del examen: "+nota);
    }
    public static void main(String[] args) {
        int nota=0;//Declaro la variable entera nota para pasársela a los distintos métodos
        nota = pedirRespuesta1(nota);
        nota = pedirRespuesta2(nota);
        resultadoExamen(nota);//Paso la variable nota por cada método y la voy actualizando
        // TODO code application logic here
    }
    
}
