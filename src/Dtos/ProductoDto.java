/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dtos;


/**
 *
 * @author duvan
 */
public class ProductoDto {
    private int Id;
    private String Nombre;
    private String Categoria;
    private double Precio;
    private int Stock;//Stock= Cantidad que hay de ese producto
    private int Proveedor;

    public int getId() {return Id;}
    public String getNombre() {return Nombre;}
    public String getCategoria() {return Categoria;}
    public double getPrecio() {return Precio;}
    public int getStock() {return Stock;}
    public int getProveedor() {return Proveedor;}

    public ProductoDto(int Id, String Nombre, String Categoria, double Precio, int Stock, int Proveedor) {
        this.Id = Id;
        this.Nombre = Nombre;
        this.Categoria = Categoria;
        this.Precio = Precio;
        this.Stock = Stock;
        this.Proveedor = Proveedor;
    }

    
}
