/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import Entidades.Usuario;
import Entidades.Roles;
import Dtos.UsuarioDto;
import Excepciones.ValorInvalido;

/**
 *
 * @author duvan
 */
public class UsuarioMapper {
    public UsuarioDto ToDto(Usuario usuario){
        return new UsuarioDto(usuario.getUsuario(),usuario.getContrasena().hashCode(),usuario.getRol().getRoles());
    }
    
    public Usuario ToEntity(UsuarioDto usuarioDto, Roles rol) throws ValorInvalido{
        return new Usuario(usuarioDto.getUsuario(),String.valueOf(usuarioDto.getContrasena()),rol);
    }
}
