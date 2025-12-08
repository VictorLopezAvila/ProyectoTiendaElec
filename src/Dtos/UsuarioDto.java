/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dtos;

/**
 *
 * @author duvan
 */
public class UsuarioDto {
    private String Id;
    private String Usuario;
    private String Contrasena;
    private String Rol;

    public String getId() {return Id;}
    public String getUsuario() {return Usuario;}
    public String getContrasena() {return Contrasena;}
    public String getRol() {return Rol;}

    public UsuarioDto(String Usuario, String Contrasena, String Rol) {
        this.Id = String.valueOf((Rol.toLowerCase().trim()+Usuario.toLowerCase().trim()).hashCode());
        this.Usuario = Usuario;
        this.Contrasena = Contrasena;
        this.Rol = Rol;
    }

    
}
