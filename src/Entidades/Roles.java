/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package Entidades;

/**
 *
 * @author duvan
 */
public enum Roles {
    ADMINISTRADOR("administrador"), VENDEDOR("vendedor");

    private String roles;

    Roles(String roles) {
        this.roles = roles;
    }

    public String getRoles() {
        return roles;
    }
    
    public boolean isAdmin(){
        return this == ADMINISTRADOR;
    }
}
