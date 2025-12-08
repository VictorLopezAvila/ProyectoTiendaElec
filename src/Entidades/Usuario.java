/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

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

    public void setContrasena(String Contraseña) {this.Contrasena = Contraseña;}
    public void setRol(Roles Rol) {this.Rol = Rol;}

    public Usuario( String Usuario, String Contrasena, Roles Rol) {
        this.Id = String.valueOf((Rol.getRoles().toLowerCase().trim()+Usuario.toLowerCase().trim()).hashCode());
        this.Usuario = Usuario;
        this.Contrasena = Contrasena;
        this.Rol = Rol;
    }

    @Override
    public String toString() {
        return "Usuario{" + "Id=" + Id + ", Usuario=" + Usuario + ", Contrasena=" + Contrasena + ", Rol=" + Rol + '}';
    }
    
}
