/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

/**
 *
 * @author duvan
 */
public class Cliente {
    private String Cedula;
    private String Nombre1;
    private String Nombre2;
    private String Apellido1;
    private String Apellido2;
    private String Direccion;
    private String Telefono;
    private String Correo;
    private int ComprasRealizadas;
    
    public String getCedula() {return Cedula;}
    public String getNombre1() {return Nombre1;}
    public String getNombre2() {return Nombre2;}
    public String getApellido1() {return Apellido1;}
    public String getApellido2() {return Apellido2;}
    public String getDireccion() {return Direccion;}
    public String getTelefono() {return Telefono;}
    public String getCorreo() {return Correo;}
    public int getComprasRealizadas() {return ComprasRealizadas;}

    public void setDireccion(String Direccion) {this.Direccion = Direccion;}
    public void setTelefono(String Telefono) {this.Telefono = Telefono;}
    public void setCorreo(String Correo) {this.Correo = Correo;}

    public Cliente(String Cedula, String Nombre1, String Nombre2, String Apellido1, String Apellido2, String Direccion, String Telefono, String Correo, int ComprasRealizadas) {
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
    
    private String HacerPropio(String txt) {
        txt = txt.trim().toLowerCase();
        txt= txt.substring(0);
        String txt2=txt.substring(1, txt.length());
        return txt+txt2;
    }
    
    public String GenerarNombreCompleto(){
        String nombreP1 = HacerPropio(Nombre1);
        String nombreP2 = HacerPropio(Nombre2);
        String apellidoP1 = HacerPropio(Apellido1);
        String apellidoP2 = HacerPropio(Apellido2);
        
        return nombreP1+" "+nombreP2+" "+apellidoP1+" "+apellidoP2;
    }
    
    public void RealizarCompra(){
        this.ComprasRealizadas++;
    }

    @Override
    public String toString() {
        return "Cliente{" + "Cedula=" + Cedula + ", Nombre1=" + Nombre1 + ", Nombre2=" + Nombre2 + ", Apellido1=" + Apellido1 + ", Apellido2=" + Apellido2 + ", Direccion=" + Direccion + ", Telefono=" + Telefono + ", Correo=" + Correo + ", ComprasRealizadas=" + ComprasRealizadas + '}';
    }
    
    
}
