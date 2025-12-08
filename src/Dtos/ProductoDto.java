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
    private boolean Estado;

    public int getId() {return Id;}
    public String getNombre() {return Nombre;}
    public String getCategoria() {return Categoria;}
    public double getPrecio() {return Precio;}
    public int getStock() {return Stock;}
    public int getProveedor() {return Proveedor;}
    public boolean isEstado() {return Estado;}

    public ProductoDto(String Nombre, String Categoria, double Precio, int Stock, int Proveedor) {
        this.Id = Nombre.toLowerCase().trim().hashCode();
        this.Nombre = Nombre;
        this.Categoria = Categoria;
        this.Precio = Precio;
        this.Stock = Stock;
        this.Proveedor = Proveedor;
        this.Estado = Stock==0;
    }

    
}
