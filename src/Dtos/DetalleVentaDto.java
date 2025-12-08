/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dtos;

/**
 *
 * @author duvan
 */
public class DetalleVentaDto {
    private int IdDetalle;
    private int IdVenta;
    private int ProductoVendido;
    private int CantidadProd;
    private double PrecioProd;

    public int getIdDetalle() {return IdDetalle;}
    public int getIdVenta() {return IdVenta;}
    public int getProductoVendido() {return ProductoVendido;}
    public int getCantidadProd() {return CantidadProd;}
    public double getPrecioProd() {return PrecioProd;}

    public DetalleVentaDto(int IdDetalle, int IdVenta, int ProductoVendido, int CantidadProd, double PrecioProd) {
        this.IdDetalle = IdDetalle;
        this.IdVenta = IdVenta;
        this.ProductoVendido = ProductoVendido;
        this.CantidadProd = CantidadProd;
        this.PrecioProd = PrecioProd;
    }
}
