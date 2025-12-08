/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import Entidades.Producto;
import Entidades.TipoCategoria;
import Entidades.Proveedor;
import Dtos.ProductoDto;

/**
 *
 * @author duvan
 */
public class ProductoMapper {
    public ProductoDto ToDto(Producto producto){
        return new ProductoDto(producto.getId(),producto.getNombre(),producto.getCategoria().toString(),
        producto.getPrecio(),producto.getStock(),producto.getProveedor().getId());
    }
    
    public Producto ToEntity(ProductoDto dto, TipoCategoria tipo, Proveedor proveedor){
        return new Producto(dto.getNombre(),tipo,dto.getPrecio(),dto.getStock(),proveedor);
    }
}
