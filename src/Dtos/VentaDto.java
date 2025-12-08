/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dtos;

/**
 *
 * @author duvan
 */
public class VentaDto {
    private int Id;
    private String Fecha;
    private String Cliente;
    private int[] ProductosVendidos;
    private int[] CantidadProd;
    private double[] PrecioProd;

    public int getId() {return Id;}
    public String getFecha() {return Fecha;}
    public String getCliente() {return Cliente;}
    public int[] getProductosVendidos() {return ProductosVendidos;}
    public int[] getCantidadProd() {return CantidadProd;}
    public double[] getPrecioProd() {return PrecioProd;}

    public VentaDto(String Fecha, String Cliente, int[] ProductosVendidos, int[] CantidadProd, double[] PrecioProd) {
        this.Fecha = Fecha;
        this.Cliente = Cliente;
        this.ProductosVendidos = ProductosVendidos;
        this.CantidadProd = CantidadProd;
        this.PrecioProd = PrecioProd;
    }
}
