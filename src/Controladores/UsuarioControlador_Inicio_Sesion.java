/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controladores;

import Daos.UsuarioDao;
import Dtos.UsuarioDto;
import Entidades.Roles;
import Entidades.Usuario;
import Excepciones.ValorInvalido;
import Mappers.UsuarioMapper;

/**
 *
 * @author duvan
 */
public class UsuarioControlador_Inicio_Sesion {
    private UsuarioDao usuarioDao;
    private UsuarioMapper mapper;

    public UsuarioControlador_Inicio_Sesion() {
        this.usuarioDao = new UsuarioDao();
        this.mapper = new UsuarioMapper();
    }

    public Usuario login(String usuario, String contrasena) throws Exception {
        if (usuario == null || usuario.isBlank() || contrasena == null || contrasena.isBlank()) {
            throw new ValorInvalido("Usuario y contraseña son obligatorios");
        }

        UsuarioDto dto = usuarioDao.buscarPorNombre(usuario);
        if (dto == null) {
            throw new ValorInvalido("Usuario no encontrado");
        }

        if (Integer.parseInt(dto.getContrasena()) != contrasena.hashCode()) {
            throw new ValorInvalido("Contraseña incorrecta");
        }

        Roles rol = "administrador".equalsIgnoreCase(dto.getRol()) ? Roles.ADMINISTRADOR : Roles.VENDEDOR;
        return mapper.ToEntity(dto, rol);
    }
}
