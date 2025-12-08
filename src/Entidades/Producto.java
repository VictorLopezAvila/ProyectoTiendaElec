/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import Excepciones.ValorInvalido;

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
    
    public void setPrecio(double Precio) throws ValorInvalido {ValidarPrecio(Precio);this.Precio = Precio;}
    public void setStock(int Stock) throws ValorInvalido {ValidarStock(Stock);this.Stock = Stock;}

    public Producto(String Nombre, TipoCategoria Categoria, double Precio, int Stock, Proveedor Proveedor) throws ValorInvalido {
        this.Id = Nombre.toLowerCase().trim().hashCode();
        ValidarNombre(Nombre);
        this.Nombre = Nombre;
        ValidarCategoria(Categoria);
        this.Categoria = Categoria;
        ValidarPrecio(Precio);
        this.Precio = Precio;
        ValidarStock(Stock);
        this.Stock = Stock;
        ValidarProveedor(Proveedor);
        this.Proveedor = Proveedor;
        EstablecerEstado();
    }
    
    private void ValidarNombre(String nombre) throws ValorInvalido{
        if(nombre==null || "".equals(nombre.trim())){
            throw new ValorInvalido("El nombre no puede estar vacío");
        }
    }
    
    private void ValidarCategoria(TipoCategoria categoria) throws ValorInvalido{
        if(categoria==null){
            throw new ValorInvalido("La Categoria no puede estar vacía");
        }
    }
    
    private void ValidarPrecio(double precio) throws ValorInvalido{
        if(precio<0){
            throw new ValorInvalido("El precio debe ser mayor a 0.0");
        }
    }
    
    private void ValidarStock(int stock) throws ValorInvalido{
        if(stock<0){
            throw new ValorInvalido("La cantidad del producto no puede ser negativa");
        }
    }
    
    private void ValidarProveedor(Proveedor proveedor) throws ValorInvalido{
        if(proveedor==null){
            throw new ValorInvalido("El proveedor no puede ser nulo o no se encuentra ese proveedor");
        }
    }
    
    public void EstablecerEstado(){
        this.Estado = Stock==0;
    }

    public void AñadirProducto(int Cantidad){
        this.Stock = this.Stock + Cantidad;
        EstablecerEstado();
    }
    
    public void ComprarArticulo(int Cantidad) throws ValorInvalido{
        if(Cantidad<=0){
            throw new ValorInvalido("La cantidad no puede ser 0 o menor a 0");
        }
        if(Cantidad>this.Stock){
            throw new ValorInvalido("La cantidad para comprar no puede ser mayor a lo que hay en Stock");
        }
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
