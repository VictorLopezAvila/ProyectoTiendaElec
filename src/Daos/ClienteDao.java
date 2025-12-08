/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Daos;

import Dtos.ClienteDto;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author duvan
 */
public class ClienteDao {
    private final String url;
    private final String user;
    private final String password;

    public ClienteDao() {
        this.url = "jdbc:mysql://localhost:3306/TiendaApp?useSSL=false&serverTimezone=UTC";
        this.user = "Admin";
        this.password = "Admin123@";
    }
    
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
    
    public void guardar(ClienteDto dto) {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement("INSERT INTO clientes VALUES (?,?,?,?)");
            ps.setString(1, dto.getId());
            ps.setString(2, dto.getNombre());
            ps.setString(3, dto.getEmail());
            ps.setString(4, dto.getTelefono());
            ps.execute();
        } catch (SQLException ex) {
            System.out.println("Error al conectar" + ex);
        }
    }
}
