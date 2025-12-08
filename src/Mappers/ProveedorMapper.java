/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import Entidades.Proveedor;
import Dtos.ProveedorDto;

/**
 *
 * @author duvan
 */
public class ProveedorMapper {
    public ProveedorDto ToDto(Proveedor proveedor){
        return new ProveedorDto(proveedor.getId(),proveedor.getNombre(),proveedor.getTelefono(),proveedor.getDireccion());
    }
    
    public Proveedor ToEntity(ProveedorDto proveedorDto){
        return new Proveedor(proveedorDto.getId(),proveedorDto.getNombre(),proveedorDto.getTelefono(),proveedorDto.getDireccion());
    }
}
