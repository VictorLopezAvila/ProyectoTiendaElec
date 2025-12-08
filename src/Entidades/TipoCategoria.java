/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package Entidades;

/**
 *
 * @author duvan
 */
public enum TipoCategoria {
    PERIFERICOS("perifericos"),COMPONENTES("componentes");
    
    private String categoria;

    public String getCategoria() {
        return categoria;
    }

    private TipoCategoria(String categoria) {
        this.categoria = categoria;
    }
    
}
