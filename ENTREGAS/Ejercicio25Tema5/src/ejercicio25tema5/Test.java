/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio25tema5;

import java.util.Scanner;

/**
 *
 * @author jatep
 */
public class Test {
    
    public static String pedirCantidadRAM(){//Método para pedir al usuario la memoria RAM
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduzca la cantidad de memoria RAM: ");
        String ram = entrada.nextLine();
        return ram;
    }
    
    public static int pedirDiscoDuro(){//Método para pedir al usuario tamaño del disco duro
        int disco = 0;
        Scanner entrada = new Scanner(System.in);
        do{
            System.out.println("Introduzca el tamaño del disco duro: ");
            disco = entrada.nextInt();
            if(disco%5!=0){
                System.out.println("El tamaño del disco debe ser múltiplo de 5.");
            }
        }while(disco%5!=0);
        //Hemos usado un do while para que el usuario introduzca un número múltiplo de 5, hasta que lo introduzca
        
        return disco;
    }
    
    public static String escogerProcesador(){//Método para pedir al usuario el procesador
        String cpu = "";
        int opcion = 0;
        Scanner entrada = new Scanner(System.in);
        do{
            System.out.println("Escoja un procesador del listado: ");
            System.out.println("1.- i3 7000");
            System.out.println("2.- i5 9500");
            System.out.println("3.- i7 14700K");
            System.out.println("4.- i9 12300F");
            opcion = entrada.nextInt();
            switch (opcion) {
                case 1:
                    cpu = "i3 7000";
                    break;
                case 2:
                    cpu = "i5 9500";
                    break;
                case 3:
                    cpu = "i7 14700K";
                    break;
                case 4:
                    cpu = "i9 12300F";
                    break;
                default:
                    System.out.println("Debe elegir un procesador de la lista");
            }
        }while(opcion<=0||opcion>4);
        //Con un do while y un switch a modo de menú, y devolvemos el String del procesador escogido
        return cpu;
    }
    
    public static String pedirGrafica(){//Método para pedir al usuario el modelo de gráfica directamente introducido por el usuario como String
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduzca la tarjeta gráfica: ");
        String grafica = entrada.nextLine();
        return grafica;
    }
    
    public static float pedirPrecio(){//Método para pedir al usuario el precio del equipo
        float precio;
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduzca el precio: ");
        do{
            precio = entrada.nextFloat();
            if(precio<=0){
                System.out.println("El precio debe ser mayor que 0.");
            }
        }while(precio<=0);
       //Un do while por si introduce un precio menor o igual a 0
        return precio;
    }
    
    public static int pedirPulgadasMonitor(){//Método para pedir al usuario el tamaño del monitor
        int pulgadas;
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduzca el tamaño del monitor: ");
        do{
            pulgadas = entrada.nextInt();
            if(pulgadas<=14){
                System.out.println("El tamaño en pulgadas debe ser mayor que 14.");
            }
        }while(pulgadas<=14);
        //El tamaño debe ser como mínimo 14
        return pulgadas;
    }
    
    public static String pedirTeclado(){//Método para pedir al usuario el modelo de teclado
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduzca el modelo de teclado: ");
        String teclado = entrada.nextLine();
        return teclado;
    }
    
    public static String pedirRaton(){//Método para pedir al usuario el modelo de ratón
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduzca el modelo del ratón: ");
        String raton = entrada.nextLine();
        return raton;
    }
    
    public static String pedirMarcaPortatil(){//Método para pedir al usuario la marca del portátil
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduzca la marca del portátil: ");
        String modelo = entrada.nextLine();
        return modelo;
    }
    public static String pedirPulgadasPantalla(){//Método para pedir al usuario las pulgadas de la pantalla
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduzca el tamaño de la pantalla en pulgadas: ");
        String pantalla = entrada.nextLine();
        return pantalla;
    }
    
    public static float pedirPeso(){//Método para pedir al usuario el peso del portátil
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduzca el peso del portátil: ");
        float peso = entrada.nextFloat();
        return peso;
    }
    
    
    public static void main(String[] args) {
        
        //Creamos dos objetos de la clase Servidor y dos de la clase Portatil mediante constructor parametrizado
        Servidor s1 = new Servidor(pedirCantidadRAM(),pedirDiscoDuro(),escogerProcesador(),pedirGrafica(),pedirPrecio(),pedirPulgadasMonitor(),
                pedirTeclado(),pedirRaton());
        
        Servidor s2 = new Servidor(pedirCantidadRAM(),pedirDiscoDuro(),escogerProcesador(),pedirGrafica(),pedirPrecio(),pedirPulgadasMonitor(),
                pedirTeclado(),pedirRaton());
        
        Portatil p1 = new Portatil(pedirCantidadRAM(),pedirDiscoDuro(),escogerProcesador(),pedirGrafica(),pedirPrecio(),
                pedirMarcaPortatil(), pedirPulgadasPantalla(), pedirPeso());
        
        Portatil p2 = new Portatil(pedirCantidadRAM(),pedirDiscoDuro(),escogerProcesador(),pedirGrafica(),pedirPrecio(),
               pedirMarcaPortatil(), pedirPulgadasPantalla(), pedirPeso());
        //En cada objeto que creamos pasamos como parámetro el método que pide al usuario la información correspondiente a cada atributo
        
        //Creamos un Servidor y un Portatil pasando parámetros con setters
        
        Servidor s3 = new Servidor();
        s3.setCantidadRAM(pedirCantidadRAM());
        s3.setCapacidadDisco(pedirDiscoDuro());
        s3.setModeloGrafica(pedirGrafica());
        s3.setModeloProcesador(escogerProcesador());
        s3.setPrecio(pedirPrecio());
        s3.setTamanioMonitor(pedirPulgadasMonitor());
        s3.setModeloTectado(pedirTeclado());
        s3.setModeloRaton(pedirRaton());
        
        Portatil p3 = new Portatil();
        p3.setCantidadRAM(pedirCantidadRAM());
        p3.setCapacidadDisco(pedirDiscoDuro());
        p3.setModeloGrafica(pedirGrafica());
        p3.setModeloProcesador(escogerProcesador());
        p3.setPrecio(pedirPrecio());
        p3.setMarca(pedirMarcaPortatil());
        p3.setTamanioPantalla(pedirPulgadasPantalla());
        p3.setPeso(pedirPeso());
        //Asignamos con los setters los parámetros uno a uno a través de los métodos específicos
        
        //Mostrar equipos
        System.out.println("--- Servidor 1 ---");
        s1.mostrarServidor();
        System.out.println("--- Servidor 2 ---");
        s2.mostrarServidor();
        
        System.out.println("--- Portátil 1 ---");
        p1.mostrarPortatil();
        System.out.println("--- Portátil 2 ---");
        p2.mostrarPortatil();
        
        System.out.println("--- Servidor 3 ---");
        s3.mostrarServidor();
        System.out.println("--- Portátil 3 ---");
        p3.mostrarPortatil();
    }
    
}
