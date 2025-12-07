/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Productos;

import Proveedores.Proveedor;

/**
 *
 * @author duvan
 */
public class Producto {
    private int Id;
    private String Nombre;
    private TipoCategoria Categoria;
    private double Precio;
    private int Stock;//Stock= Cantidad que hay de ese producto
    private Proveedor Proveedor;
    private boolean Estado;//True=Necesita restablecimiento

    public int getId() {return Id;}
    public String getNombre() {return Nombre;}
    public TipoCategoria getCategoria() {return Categoria;}
    public double getPrecio() {return Precio;}
    public int getStock() {return Stock;}
    public Proveedor getProveedor() {return Proveedor;}
    public boolean isEstado() {return Estado;}
    
    public void setPrecio(double Precio) {this.Precio = Precio;}
    public void setStock(int Stock) {this.Stock = Stock;}

    public Producto(String Nombre, TipoCategoria Categoria, double Precio, int Stock, Proveedor Proveedor) {
        this.Id = Nombre.hashCode();
        this.Nombre = Nombre;
        this.Categoria = Categoria;
        this.Precio = Precio;
        this.Stock = Stock;
        this.Proveedor = Proveedor;
        EstablecerEstado();
    }
    
    public void EstablecerEstado(){
        this.Estado = Stock==0;
    }

    public void AñadirProducto(int Cantidad){
        this.Stock = this.Stock + Cantidad;
        EstablecerEstado();
    }
    
    public void ComprarArticulo(int Cantidad){
        this.Stock = this.Stock - Cantidad;
        EstablecerEstado();
    }
    
    public double getValorInventario(){
        return this.Stock * this.Precio;
    }

    @Override
    public String toString() {
        return "Producto{" + "Id=" + Id + ", Nombre=" + Nombre + ", Categoria=" + Categoria + ", Precio=" + Precio + ", Stock=" + Stock + ", Proveedor=" + Proveedor + ", Estado=" + Estado + '}';
    }
}
