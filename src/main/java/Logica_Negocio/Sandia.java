/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica_Negocio;

/**
 *
 * @author Edinson Huila Chantre
 */
public class Sandia extends Producto{
public Sandia(){


}

    public Sandia(int precio) {
        super(precio);
    }

    @Override
    public String InformacionProducto() {
return "el precio de la sandia es:"+"\t"+ this.precio;
}
    
}
 