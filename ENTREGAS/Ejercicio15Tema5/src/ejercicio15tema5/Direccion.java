/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio15tema5;

/**
 *
 * @author hate_
 */
public class Direccion {
    
    //Atributos
    private String calle;
    private int numero;
    private String piso;
    private String ciudad;
    
    //Gettes y setters
    public void setCalle(String ca){
        calle = ca;
    }
    public String getCalle(){
        return calle;
    }
    
    public void setNumero(int n){
        numero = n;
    }
    public int getNumero(){
        return numero;
    }
    
    public void setPiso(String p){
        piso = p;
    }
    public String getPiso(){
        return piso;
    }
    
    public void setCiudad(String ci){
        ciudad = ci;
    }
    public String getCiudad(){
        return ciudad;
    }
    
    //Cosntructores
    Direccion(){
        calle = "";
        numero = 0;
        piso = "";
        ciudad = "";
    }
    
    Direccion(String ca, int n, String p, String ci){
        calle = ca;
        numero = n;
        piso = p;
        ciudad = ci;
    }
    
    //Método mostrar
    public void mostrarDireccion(){
        System.out.println("Calle: "+calle);
        System.out.println("Número: "+numero);
        System.out.println("Piso: "+piso);
        System.out.println("Ciudad: "+ciudad);
    }
    
    //Método toString
    @Override
    public String toString(){
        return "Dirección{"
                +"Calle: "+calle
                +" número: "+numero
                +" piso: "+piso
                +" ciudad: "+ciudad
                +"}";
    }
    
}
