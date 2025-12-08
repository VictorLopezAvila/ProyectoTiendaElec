/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import Entidades.Venta;
import Dtos.VentaDto;


/**
 *
 * @author duvan
 */
public class VentaMapper {
    public VentaDto ToDto(Venta venta){
        return new VentaDto(venta.getId(),venta.getFecha().toString(),venta.getCliente().getCedula());
    }
    
//    public Venta ToEntidad(VentaDto dto){
//        
//    }
}
