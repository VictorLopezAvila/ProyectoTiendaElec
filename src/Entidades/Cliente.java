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

    public void setDireccion(String Direccion) throws ValorInvalido {ValidarNoVacio(Direccion);this.Direccion = Direccion;}
    public void setTelefono(String Telefono) throws ValorInvalido {ValidarTelefono(Telefono);this.Telefono = Telefono;}
    public void setCorreo(String Correo) throws ValorInvalido {ValidarCorreo(Correo);this.Correo = Correo;}   

    public Cliente(String Cedula, String Nombre1, String Nombre2, String Apellido1, String Apellido2, String Direccion, String Telefono, String Correo, int ComprasRealizadas) throws ValorInvalido {
        ValidarCedula(Cedula);
        this.Cedula = Cedula;
        ValidarNombreApellido1(Nombre1);
        ValidarNombreApellido1(Apellido1);
        this.Nombre1 = Nombre1;
        this.Apellido1 = Apellido1;
        ValidarNombreApellido2(Nombre2);
        ValidarNombreApellido2(Apellido2);
        this.Nombre2 = Nombre2;
        this.Apellido2 = Apellido2;
        ValidarNoVacio(Direccion);
        this.Direccion = Direccion;
        ValidarTelefono(Telefono);
        this.Telefono = Telefono;
        ValidarCorreo(Correo);
        this.Correo = Correo;
        ValidarComprasRealizadas(ComprasRealizadas);
        this.ComprasRealizadas = ComprasRealizadas;
    }
    
    private void ValidarCedula(String cedula) throws ValorInvalido{
        ValidarNoVacio(cedula);
        if (cedula.length() != 9) {
            throw new ValorInvalido("Deben ser 9 digitos de la cedula ejemplo: 504730273");
        }
        if(cedula.matches(".*[a-zA-Z].*")){
            throw new ValorInvalido("No deben haber letras en la cedula");
        }
    }
    
    private void ValidarNombreApellido1(String nom) throws ValorInvalido{
        ValidarNoVacio(nom);
        if (!nom.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$")) {
            throw new ValorInvalido("El nombre o Apellido solo puede tener letras y espacios");
        }
    }
    
    private void ValidarNombreApellido2(String nom) throws ValorInvalido{
        if (!nom.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$")) {
            throw new ValorInvalido("El nombre o Apellido solo puede tener letras y espacios");
        }
    }
    
    private void ValidarNoVacio(String direc) throws ValorInvalido{
        if(direc ==null || "".equals(direc.trim())) {
            throw new ValorInvalido("Dejaste algún valor vacío que no sea Nombre2 o apellido2 sin llenar");
        }
    }
    
    private void ValidarTelefono(String numero) throws ValorInvalido {
        ValidarNoVacio(numero);
        if (!numero.matches("^\\d+$")) {
            throw new ValorInvalido("Solo se permiten dígitos");
        }
        if (numero.length() != 8) {
            throw new ValorInvalido("Deben ser 8 digitos");
        }
        if (!numero.matches("^[245678]\\d{7}$")) {
            throw new ValorInvalido("El teléfono debe ser un número de Costa Rica válido de 8 dígitos.");
        }
    }
    
    private void ValidarCorreo(String correo) throws ValorInvalido {
        ValidarNoVacio(correo);
        if (!correo.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new ValorInvalido("Formato de correo inválido Ejemplo: nombre@dominio.com");
        }
    }
    
    private void ValidarComprasRealizadas(int Realizadas) throws ValorInvalido{
        if(Realizadas<0){
            throw new ValorInvalido("No pueden ser compras negativas");
        }
    }
    
    public String GenerarNombreCompleto(){
        String nombreP1 = Nombre1;
        String nombreP2 = Nombre2;
        String apellidoP1 = Apellido1;
        String apellidoP2 = Apellido2;
        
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
