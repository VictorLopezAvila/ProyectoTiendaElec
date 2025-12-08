/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controladores;

import Daos.ClienteDao;
import Dtos.ClienteDto;
import Entidades.Cliente;
import Excepciones.ValorInvalido;
import Mappers.ClienteMapper;
import java.util.List;

/**
 *
 * @author duvan
 */
public class ClienteControlador {
    private ClienteDao clienteDao;
    private ClienteMapper mapper;

    public ClienteControlador() {
        this.clienteDao = new ClienteDao();
        this.mapper = new ClienteMapper();
    }
    
    public void archivarCliente(Cliente cliente) throws Exception{
        ClienteDto dto = mapper.ToDto(cliente);
        clienteDao.guardar(dto);
    }
    
    public void actualizarCliente(Cliente cliente) throws Exception {
        ClienteDto dto = mapper.ToDto(cliente);
        clienteDao.actualizar(dto);
    }

    public void eliminarCliente(String cedula) throws Exception {
        if (cedula == null || cedula.isBlank()) {
            throw new ValorInvalido("La cédula es obligatoria");
        }
        clienteDao.eliminar(cedula);
    }

    public List<ClienteDto> enlistarClientes() throws Exception {
        return clienteDao.obtenerTodo();
    }

    public Cliente buscarPorCedula(String cedula) throws Exception {
        ClienteDto dto = clienteDao.buscar(cedula);
        return dto != null ? mapper.ToEntity(dto) : null;
    }
}
