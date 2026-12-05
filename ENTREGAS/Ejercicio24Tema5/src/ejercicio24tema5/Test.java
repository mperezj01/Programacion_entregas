/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio24tema5;

/**
 *
 * @author jatep
 */
public class Test {
    
    
    public static void main(String[] args) {
        
        //Creamos los objetos de cada tipo de producto y asignamos mediante el constructor parametrizado
        ProductosCongelados prodC = new ProductosCongelados("12/01/2027", 199876, -10);
        ProductosFrescos prodF = new ProductosFrescos("25/02/2027", 227364, "07/01/2027", "España");
        ProductosRefrigerados prodR = new ProductosRefrigerados("10/12/2026", 1413543, 222723);
        
        //Mostrar los datos
        prodC.mostrarProductosFrescos();
        prodF.mostrarProductosFrescos();
        prodR.mostrarProductosRefrigerados();
    }
    
}
