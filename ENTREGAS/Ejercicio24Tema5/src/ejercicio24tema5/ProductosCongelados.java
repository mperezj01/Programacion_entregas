/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio24tema5;

/**
 *
 * @author alumno
 */
public class ProductosCongelados extends Producto{
    
    //Atributos
    private int temperaturaCongelacion;
    
    //Getter y setter
    public void setTemperaturaCongelacion(int temp){
        temperaturaCongelacion = temp;
    }
    public int setTemperaturaCongelacion(){
        return temperaturaCongelacion;
    }
    
    //Constructores
    public ProductosCongelados(){
        super();
        temperaturaCongelacion = 0;
    }
    public ProductosCongelados(String fc, int numL, int temp){
        super(fc, numL);
        temperaturaCongelacion = temp;
    }
    
    //Métodos mostrar
    public void mostrarProductosFrescos(){
        super.mostrarProducto();
        System.out.println("Temperatura de congelación: "+temperaturaCongelacion);
    }
    
}
