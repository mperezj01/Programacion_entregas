/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio24tema5;

/**
 *
 * @author alumno
 */
public class ProductosRefrigerados extends Producto{
    
    //Atributos
    private int codigoSupervision;
    
    //Getter y setter
    public void setCodigoSupervision(int codS){
        codigoSupervision = codS;
    }
    public int getCodigoSupervision(){
        return codigoSupervision;
    }
    
    //Constructores
    public ProductosRefrigerados(){
        super();
        codigoSupervision = 0;
    }
    
    public ProductosRefrigerados(String fc, int numL, int codS){
        super(fc, numL);
        codigoSupervision = codS;
    }
    
    //Métodos mostrar
    public void mostrarProductosRefrigerados(){
        super.mostrarProducto();
        System.out.println("Código de supervisión: "+codigoSupervision);
    }
    
    @Override
    public String toString(){
        return super.toString()
                +" Código de supervisión: "+codigoSupervision;
    }
    
}
