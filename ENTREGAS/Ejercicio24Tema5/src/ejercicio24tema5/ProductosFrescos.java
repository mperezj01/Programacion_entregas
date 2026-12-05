/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio24tema5;

/**
 *
 * @author alumno
 */
public class ProductosFrescos extends Producto{
    
    //Atributos
    private String fechaEnvasado;
    private String paisOrigen;
    
    //Getters y setters
    public void setFechaEnvasado(String fe){
        fechaEnvasado = fe;
    }
    public String getFechaEnvasado(){
        return fechaEnvasado;
    }
    
    public void setPaisOrigen(String pais){
        paisOrigen = pais;
    }
    public String getPaisOrigen(){
        return paisOrigen;
    }
    
    //Constructores
    public ProductosFrescos(){
        super();
        fechaEnvasado = "";
        paisOrigen = "";
    }
    public ProductosFrescos(String fc, int numL, String fe, String pais){
        super(fc, numL);
        fechaEnvasado = fe;
        paisOrigen = pais;
    }
    
    //Métodos mostrar
    public void mostrarProductosFrescos(){
        super.mostrarProducto();
        System.out.println("Fecha de envasado: "+fechaEnvasado);
        System.out.println("País de origen: "+paisOrigen);
    }
    
    @Override
    public String toString(){
        return super.toString()
                + "Fecha de envasado "+fechaEnvasado
                + " País de origen: "+paisOrigen;
    }
}
