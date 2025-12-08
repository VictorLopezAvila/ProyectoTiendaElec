/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controladores;

import Daos.ProductoDao;
import Dtos.ProductoDto;
import Entidades.Producto;
import Entidades.Proveedor;
import Entidades.TipoCategoria;
import Excepciones.ValorInvalido;
import Mappers.ProductoMapper;
import java.util.List;

/**
 *
 * @author duvan
 */
public class ProductoControlador {
    private ProductoDao productoDao;
    private ProductoMapper mapper;

    public ProductoControlador() {
        this.productoDao = new ProductoDao();
        this.mapper = new ProductoMapper();
    }
    
    public void archivarProducto(String nombre, TipoCategoria categoria, double precio, int stock, Proveedor proveedor) throws Exception {
        Producto producto = new Producto(nombre, categoria, precio, stock, proveedor);
        ProductoDto dto = mapper.ToDto(producto);
        productoDao.guardar(dto);
    }

    public void actualizarProducto(Producto producto) throws Exception {
        ProductoDto dto = mapper.ToDto(producto);
        productoDao.actualizar(dto);
    }

    public void eliminarProducto(String nombreProducto) throws Exception {
        if (nombreProducto == null) {
            throw new ValorInvalido("Id de producto inválido");
        }
        productoDao.eliminar(nombreProducto);
    }

    public List<ProductoDto> listarProductos() throws Exception {
        return productoDao.obtenerTodo();
    }
}
