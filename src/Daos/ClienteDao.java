/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Daos;

import Dtos.ClienteDto;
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
public class ClienteDao {
    private final String url;
    private final String user;
    private final String password;

    public ClienteDao() {
        this.url = "jdbc:mysql://localhost:3306/tienda_electronica?useSSL=false&serverTimezone=UTC";
        this.user = "Admin";
        this.password = "Admin123@";
    }
    
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
    
    public void guardar(ClienteDto dto) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("INSERT INTO clientes VALUES (?,?,?,?,?,?,?,?,?)");
            ps.setString(1, dto.getCedula());
            ps.setString(2, dto.getNombre1());
            ps.setString(3, dto.getNombre2());
            ps.setString(4, dto.getApellido1());
            ps.setString(5, dto.getApellido2());
            ps.setString(6, dto.getDireccion());
            ps.setString(7, dto.getTelefono());
            ps.setString(8, dto.getCorreo());
            ps.setInt(9, dto.getComprasRealizadas());
            ps.execute();
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
    }
    
    public void eliminar(String cedula) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("DELETE FROM clientes WHERE cedula=?");
            ps.setString(1, cedula);
            ps.execute();
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
    }

    public void actualizar(ClienteDto dto) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("UPDATE clientes SET direccion=?, telefono=?,correo=?  WHERE cedula=? ");
            ps.setString(1, dto.getDireccion());
            ps.setString(2, dto.getTelefono());
            ps.setString(3, dto.getCorreo());
            ps.setString(4, dto.getCedula());
            ps.execute();
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
    }

    public ClienteDto buscar(String cedula) throws Exception {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("SELECT * FROM clientes WHERE cedula=?");
            ps.setString(1, cedula);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                return new ClienteDto(rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6),rs.getString(7),rs.getString(8),rs.getInt(9));
            }
        } catch (SQLException ex) {
            throw new Exception("Error al conectar" + ex);
        }
        return null;
    }
    
   
    public List<ClienteDto> obtenerTodo() throws Exception{ 
          List<ClienteDto> list = new ArrayList<>();

    try {
        Connection cn = getConnection();
        PreparedStatement ps = cn.prepareStatement("SELECT * FROM clientes");
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            list.add(new ClienteDto(
                    rs.getString("Cedula"),
                    rs.getString("Nombre1"),
                    rs.getString("Nombre2"),
                    rs.getString("Apellido1"),
                    rs.getString("Apellido2"),
                    rs.getString("Direccion"),
                    rs.getString("Telefono"),
                    rs.getString("Correo"),
                    rs.getInt("ComprasRealizadas")
            ));
        }

    } catch (SQLException ex) {
        System.out.println("Error: " + ex);
    }

    return list;
    }
}
