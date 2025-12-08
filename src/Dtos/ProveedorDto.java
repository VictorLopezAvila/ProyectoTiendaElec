/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dtos;

/**
 *
 * @author duvan
 */
public class ProveedorDto {
    private int Id;
    private String Nombre;
    private String Telefono;
    private String Direccion;

    public int getId() {return Id;}
    public String getNombre() {return Nombre;}
    public String getTelefono() {return Telefono;}
    public String getDireccion() {return Direccion;}

    public void setTelefono(String Telefono){this.Telefono = Telefono;}
    public void setDireccion(String Direccion) {this.Direccion = Direccion;}

    public ProveedorDto(int Id, String Nombre, String Telefono, String Direccion) {
        this.Id = Id;
        this.Nombre = Nombre;
        this.Telefono = Telefono;
        this.Direccion = Direccion;
    }
}
