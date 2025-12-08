/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Daos;

import Dtos.ProveedorDto;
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
public class ProveedorDao {
    private final String url;
    private final String user;
    private final String password;

    public ProveedorDao() {
        this.url = "jdbc:mysql://localhost:3306/tienda_electronica?useSSL=false&serverTimezone=UTC";
        this.user = "Admin";
        this.password = "Admin123@";
    }
    
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
    
    public void guardar(ProveedorDto dto) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("INSERT INTO proveedores VALUES (?,?,?)");
            ps.setString(2, dto.getNombre());
            ps.setString(3, dto.getTelefono());
            ps.setString(4, dto.getDireccion());
            ps.execute();
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
    }
    
    public void eliminar(int id) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("DELETE FROM proveedores WHERE id_proveedor=?");
            ps.setInt(1, id);
            ps.execute();
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
    }

    public void actualizar(ProveedorDto dto) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("UPDATE proveedores SET contacto=?,direccion=?  WHERE id_proveedor=? ");
            ps.setString(1, dto.getTelefono());
            ps.setString(2, dto.getDireccion());
            ps.setInt(3,dto.getId());
            ps.execute();
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
    }

    public ProveedorDto buscar(String nombre) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("SELECT * FROM proveedores WHERE id_proveedor=?");
            ps.setString(1, nombre);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                return new ProveedorDto(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4));
            }
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
        return null;
    } 
    
    public List<ProveedorDto> obtenerTodo() throws Exception{ 
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("SELECT * FROM proveedores");
            ResultSet rs= ps.executeQuery();
            List<ProveedorDto> list=new ArrayList(); 
            while (rs.next()){
                list.add(new ProveedorDto(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4)));
            }
            return list;
        } catch (SQLException ex) {
            throw new Exception("Error: "+ex);
        }
    }
}
