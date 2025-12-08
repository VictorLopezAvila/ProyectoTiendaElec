/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import Entidades.Cliente;
import Dtos.ClienteDto;
import Excepciones.ValorInvalido;

/**
 *
 * @author duvan
 */
public class ClienteMapper {
    public ClienteDto ToDto(Cliente cliente){
        return new ClienteDto(cliente.getCedula(),cliente.getNombre1(),cliente.getNombre2()
                ,cliente.getApellido1(),cliente.getApellido2(),cliente.getDireccion(),cliente.getTelefono(),
                cliente.getCorreo(),cliente.getComprasRealizadas());
    }
    
    public Cliente ToEntity(ClienteDto clienteDto) throws ValorInvalido{
        return new Cliente(clienteDto.getCedula(),clienteDto.getNombre1(),clienteDto.getNombre2()
                ,clienteDto.getApellido1(),clienteDto.getApellido2(),clienteDto.getDireccion(),clienteDto.getTelefono(),
                clienteDto.getCorreo(),clienteDto.getComprasRealizadas());
    }
}
