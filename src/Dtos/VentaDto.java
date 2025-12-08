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

    public int getId() {return Id;}
    public String getFecha() {return Fecha;}
    public String getCliente() {return Cliente;}

    public VentaDto(int Id, String Fecha, String Cliente) {
        this.Id = Id;
        this.Fecha = Fecha;
        this.Cliente = Cliente;
    }
}
