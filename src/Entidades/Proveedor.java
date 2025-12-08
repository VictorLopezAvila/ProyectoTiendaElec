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
public class Proveedor {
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

    public Proveedor(int Id, String Nombre, String Telefono, String Direccion) throws ValorInvalido {
        ValidarId(Id);
        this.Id = Id;
        ValidarNombre(Nombre);
        this.Nombre = Nombre;
        ValidarTelefono(Telefono);
        this.Telefono = Telefono;
        ValidarDireccion(Direccion);
        this.Direccion = Direccion;
    }
    
    private void ValidarId(int id) throws ValorInvalido{
        if(id<0){
            throw new ValorInvalido("El valor Id debe ser mayor a 0");
        }
    }
    
    private void ValidarNombre(String nombre) throws ValorInvalido {
        if (nombre == null || "".equals(nombre)) {
            throw new ValorInvalido("El nombre no puede estar vacío o nulo");
        }

        if (nombre.length() > 30) {
            throw new ValorInvalido("El nombre debe ser menor a 30 caracteres");
        }

    }
    
    private void ValidarTelefono(String numero) throws ValorInvalido {
        if(numero ==null || "".equals(numero.trim())) {
            throw new ValorInvalido("El telefono no puede estar vacío");
        }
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
    
    private void ValidarDireccion(String direc) throws ValorInvalido{
        if(direc ==null || "".equals(direc.trim())) {
            throw new ValorInvalido("La dirección no puede estar vacía");
        }
    }
    
    @Override
    public String toString() {
        return "Proveedor{" + "Id=" + Id + ", Nombre=" + Nombre + ", Telefono=" + Telefono + ", Direccion=" + Direccion + '}';
    }

    
}
