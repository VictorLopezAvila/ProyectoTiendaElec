/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controladores;

import Daos.ProveedorDao;
import Dtos.ProveedorDto;
import Entidades.Proveedor;
import Excepciones.ValorInvalido;
import Mappers.ProveedorMapper;
import java.util.List;

/**
 *
 * @author duvan
 */
public class ProveedorControlador {
    private ProveedorDao proveedorDao;
    private ProveedorMapper mapper;

    public ProveedorControlador() {
        this.proveedorDao = new ProveedorDao();
        this.mapper = new ProveedorMapper();
    }
    
    public void registrarProveedor(Proveedor proveedor) throws Exception {
        ProveedorDto dto = mapper.ToDto(proveedor);
        proveedorDao.guardar(dto);
    }

    public void actualizarProveedor(Proveedor proveedor) throws Exception {
        ProveedorDto dto = mapper.ToDto(proveedor);
        proveedorDao.actualizar(dto);
    }

    public void eliminarProveedor(int id) throws Exception {
        if (id <= 0) {
            throw new ValorInvalido("Id de proveedor inválido");
        }
        proveedorDao.eliminar(id);
    }

    public List<ProveedorDto> listarProveedores() throws Exception {
        return proveedorDao.obtenerTodo();
    }
    
}
