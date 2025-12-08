/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Daos;

import Dtos.UsuarioDto;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author duvan
 */
public class UsuarioDao {
    private final String url;
    private final String user;
    private final String password;

    public UsuarioDao() {
        this.url = "jdbc:mysql://localhost:3306/tienda_electronica?useSSL=false&serverTimezone=UTC";
        this.user = "Admin";
        this.password = "Admin123@";
    }
    
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
    
    public void guardar(UsuarioDto dto) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("INSERT INTO usuarios VALUES (?,?,?,?)");
            ps.setString(1, dto.getId());
            ps.setString(2, dto.getUsuario());
            ps.setInt(3, dto.getContrasena().hashCode());
            ps.setString(4, dto.getRol());
            ps.execute();
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
    }
    
    public void eliminar(String id) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("DELETE FROM usuarios WHERE id_usuario=?");
            ps.setString(1, id);
            ps.execute();
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
    }

    public void actualizar(UsuarioDto dto) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("UPDATE usuarios SET password_hash=?  WHERE id_usuario=? ");
            ps.setInt(1, dto.getContrasena().hashCode());
            ps.setString(2, dto.getId());
            ps.execute();
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
    }

    public UsuarioDto buscarPorNombre(String nombre) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("SELECT * FROM usuarios WHERE username=?");
            ps.setString(1, nombre);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                return new UsuarioDto(rs.getString(2),rs.getString(3),rs.getString(4));
            }
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
        return null;
    }
    
    public UsuarioDto buscarPorId(String id) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("SELECT * FROM usuarios WHERE id_usuario=?");
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                return new UsuarioDto(rs.getString(2),rs.getString(3),rs.getString(4));
            }
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
        return null;
    } 
    
    public List<UsuarioDto> obtenerTodo() throws Exception{ 
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("SELECT * FROM usuarios");
            ResultSet rs= ps.executeQuery();
            List<UsuarioDto> list=new ArrayList(); 
            while (rs.next()){
                list.add(new UsuarioDto(rs.getString(2),rs.getString(3),rs.getString(4)));
            }
            return list;
        } catch (SQLException ex) {
            throw new Exception("Error: "+ex);
        }
    }
}
