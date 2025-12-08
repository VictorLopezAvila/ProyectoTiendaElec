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
public class Usuario {
    private String Id;
    private String Usuario;
    private String Contrasena;
    private Roles Rol;

    public String getId() {return Id;}
    public String getUsuario() {return Usuario;}
    public String getContrasena() {return Contrasena;}
    public Roles getRol() {return Rol;}

    public void setContrasena(String Contraseña) throws ValorInvalido {
        if(Contraseña.equals(this.Contrasena)){
            throw new ValorInvalido("La contraseña nueva no puede ser igual a la anterior");
        }
        ValidarContrasena(Contraseña);
        this.Contrasena = Contraseña;
    }

    public Usuario(String Usuario, String Contrasena, Roles Rol) throws ValorInvalido {
        this.Id = String.valueOf((Rol.getRoles().toLowerCase().trim()+Usuario.toLowerCase().trim()).hashCode());
        ValidarUsuario(Usuario);
        this.Usuario = Usuario.toLowerCase().trim();
        ValidarContrasena(Contrasena);
        this.Contrasena = Contrasena;
        this.Rol = Rol;
    }
    
    private void ValidarUsuario(String usuario) throws ValorInvalido {
        if (usuario == null || "".equals(usuario.trim())) {
            throw new ValorInvalido("El nombre de usuario no puede estar vacío");
        }
        if (usuario.length() < 4) {
            throw new ValorInvalido("El nombre de usuario no puede tener menos de 4 caracteres");
        }
        if (!usuario.matches("^\\S+$")) {
            throw new ValorInvalido("El nombre de usuario no puede contener espacios");
        }
    }
    
    private void ValidarContrasena(String contrasena) throws ValorInvalido{
        if (contrasena == null || "".equals(contrasena.trim())) {
            throw new ValorInvalido("La contraseña no puede estar vacía");
        }
        if(contrasena.length()<8){
            throw new ValorInvalido("La contraseña no puede tener menos de 8 caracteres");
        }
        if (!contrasena.matches("^(?=.*[A-Za-z])(?=.*\\d)(?=.*[^A-Za-z0-9]).+$")) {
            throw new ValorInvalido("La contraseña debe contener al menos una letra, un número y un símbolo Ejemplo Ejemplo123@");
        }
        if(!contrasena.equals(contrasena.trim())){
            throw new ValorInvalido("La contraseña no puede tener espacios al inicio o final");
        }
    }
    
    private void ValidarRol(Roles rol) throws ValorInvalido{
        if(rol==null){
            throw new ValorInvalido("El rol no puede ser nulo");
        }
    }

    @Override
    public String toString() {
        return "Usuario{" + "Id=" + Id + ", Usuario=" + Usuario + ", Contrasena=" + Contrasena + ", Rol=" + Rol + '}';
    }
    
}
