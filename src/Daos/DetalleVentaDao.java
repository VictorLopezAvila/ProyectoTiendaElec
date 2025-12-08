/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Daos;

import Dtos.DetalleVentaDto;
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
public class DetalleVentaDao {
    private final String url;
    private final String user;
    private final String password;

    public DetalleVentaDao() {
        this.url = "jdbc:mysql://localhost:3306/tienda_electronica?useSSL=false&serverTimezone=UTC";
        this.user = "Admin";
        this.password = "Admin123@";
    }
    
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
    
    public void guardar(DetalleVentaDto dto) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("INSERT INTO detalle_ventas VALUES (?,?,?,?,?)");
            ps.setInt(1, dto.getIdDetalle());
            ps.setInt(2, dto.getIdVenta());
            ps.setInt(3, dto.getProductoVendido());
            ps.setInt(4, dto.getCantidadProd());
            ps.setDouble(5, dto.getPrecioProd());
            ps.execute();
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
    }
    
    public void eliminar(String idVenta) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("DELETE FROM detalle_ventas WHERE id_venta=?");
            ps.setString(1, idVenta);
            ps.execute();
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
    }

    public void actualizar(DetalleVentaDto dto) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("UPDATE detalle_ventas SET id_producto=?,cantidad=?,precio_unitario=? WHERE id_venta=? ");
            ps.setDouble(1, dto.getProductoVendido());
            ps.setInt(2, dto.getCantidadProd());
            ps.setDouble(2, dto.getPrecioProd());
            ps.execute();
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
    }

    public DetalleVentaDto buscar(String idVenta) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("SELECT * FROM detalle_ventas WHERE id_venta=?");
            ps.setString(1, idVenta);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                return new DetalleVentaDto(rs.getInt(1),rs.getInt(2),rs.getInt(3),rs.getInt(4),rs.getDouble(5));
            }
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
        return null;
    } 
    public List<DetalleVentaDto> obtenerTodo() throws Exception{ 
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("SELECT * FROM detalle_ventas");
            ResultSet rs= ps.executeQuery();
            List<DetalleVentaDto> list=new ArrayList(); 
            while (rs.next()){
                list.add(new DetalleVentaDto(rs.getInt(1),rs.getInt(2),rs.getInt(3),rs.getInt(4),rs.getDouble(5)));
            }
            return list;
        } catch (SQLException ex) {
            throw new Exception("Error: "+ex);
        }
    }
}
