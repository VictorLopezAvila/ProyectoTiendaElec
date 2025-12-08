/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Daos;

import Dtos.VentaDto;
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
public class VentaDao {
    private final String url;
    private final String user;
    private final String password;

    public VentaDao() {
        this.url = "jdbc:mysql://localhost:3306/tienda_electronica?useSSL=false&serverTimezone=UTC";
        this.user = "Admin";
        this.password = "Admin123@";
    }
    
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
    
    public void guardar(VentaDto dto) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("INSERT INTO ventas VALUES (?,?,?)");
            ps.setInt(1, dto.getId());
            ps.setString(2, dto.getFecha());
            ps.setString(3, dto.getCliente());
            ps.execute();
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
    }
    
    public void eliminar(String idVenta) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("DELETE FROM ventas WHERE id_venta=?");
            ps.setString(1, idVenta);
            ps.execute();
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
    }

    public VentaDto buscar(String idVenta) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("SELECT * FROM ventas WHERE id_venta=?");
            ps.setString(1, idVenta);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                return new VentaDto(rs.getInt(1),rs.getString(2),rs.getString(3));
            }
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
        return null;
    }
    
    public List<VentaDto> obtenerTodo() throws Exception{ 
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("SELECT * FROM ventas");
            ResultSet rs= ps.executeQuery();
            List<VentaDto> list=new ArrayList(); 
            while (rs.next()){
                list.add(new VentaDto(rs.getInt(1),rs.getString(2),rs.getString(3)));
            }
            return list;
        } catch (SQLException ex) {
            throw new Exception("Error: "+ex);
        }
    }
}
