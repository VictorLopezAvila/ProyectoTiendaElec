/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Daos;

import Dtos.ProductoDto;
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
public class ProductoDao {
    private final String url;
    private final String user;
    private final String password;

    public ProductoDao() {
        this.url = "jdbc:mysql://localhost:3306/tienda_electronica?useSSL=false&serverTimezone=UTC";
        this.user = "Admin";
        this.password = "Admin123@";
    }
    
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
    
    public void guardar(ProductoDto dto) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("INSERT INTO productos VALUES (?,?,?,?,?,?,?)");
            ps.setInt(1, dto.getId());
            ps.setString(2, dto.getNombre());
            ps.setString(3, dto.getCategoria());
            ps.setDouble(4, dto.getPrecio());
            ps.setInt(5, dto.getStock());
            ps.setInt(6, dto.getProveedor());
            ps.setBoolean(7, dto.isEstado());
            ps.execute();
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
    }
    
    public void eliminar(String Nombre) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("DELETE FROM productos WHERE nombre=?");
            ps.setString(1, Nombre);
            ps.execute();
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
    }

    public void actualizar(ProductoDto dto) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("UPDATE productos SET precio=?,stock=?  WHERE nombre=? ");
            ps.setDouble(1, dto.getPrecio());
            ps.setInt(2, dto.getStock());
            ps.setString(2, dto.getNombre());
            ps.execute();
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
    }

    public ProductoDto buscar(String nombre) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("SELECT * FROM productos WHERE nombre=?");
            ps.setString(1, nombre);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                return new ProductoDto(rs.getString(1),rs.getString(2),rs.getDouble(3),rs.getInt(4),rs.getInt(5));
            }
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
        return null;
    }
    
    public ProductoDto buscarPorId(int id) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("SELECT * FROM productos WHERE id_producto=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                return new ProductoDto(rs.getString(2),rs.getString(3),rs.getDouble(4),rs.getInt(5),rs.getInt(6));
            }
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
        return null;
    } 
    
    public List<ProductoDto> obtenerTodo() throws Exception{ 
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("SELECT * FROM productos");
            ResultSet rs= ps.executeQuery();
            List<ProductoDto> list=new ArrayList(); 
            while (rs.next()){
                list.add(new ProductoDto(rs.getString(2),rs.getString(3),rs.getDouble(4),rs.getInt(5),rs.getInt(6)));
            }
            return list;
        } catch (SQLException ex) {
            throw new Exception("Error: "+ex);
        }
    }
}
