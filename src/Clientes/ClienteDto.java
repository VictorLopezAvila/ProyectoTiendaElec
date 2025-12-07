/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clientes;

/**
 *
 * @author duvan
 */
public class ClienteDto {
    private final String Cedula;
    private final String Nombre1;
    private final String Nombre2;
    private final String Apellido1;
    private final String Apellido2;
    private final String Direccion;
    private final String Telefono;
    private final String Correo;
    private final int ComprasRealizadas;
    
    public String getCedula() {return Cedula;}
    public String getNombre1() {return Nombre1;}
    public String getNombre2() {return Nombre2;}
    public String getApellido1() {return Apellido1;}
    public String getApellido2() {return Apellido2;}
    public String getDireccion() {return Direccion;}
    public String getTelefono() {return Telefono;}
    public String getCorreo() {return Correo;}
    public int getComprasRealizadas() {return ComprasRealizadas;}

    public ClienteDto(String Cedula, String Nombre1, String Nombre2, String Apellido1, String Apellido2, String Direccion, String Telefono, String Correo, int ComprasRealizadas) {
        this.Cedula = Cedula;
        this.Nombre1 = Nombre1;
        this.Nombre2 = Nombre2;
        this.Apellido1 = Apellido1;
        this.Apellido2 = Apellido2;
        this.Direccion = Direccion;
        this.Telefono = Telefono;
        this.Correo = Correo;
        this.ComprasRealizadas = ComprasRealizadas;
    }
}
