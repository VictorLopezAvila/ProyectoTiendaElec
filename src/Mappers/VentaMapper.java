/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import Entidades.Venta;
import Dtos.VentaDto;
import Entidades.Cliente;
import Entidades.Producto;
import Excepciones.ValorInvalido;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author duvan
 */
public class VentaMapper {

    public VentaDto ToDto(Venta venta) {
        return new VentaDto(venta.getId(), venta.getFecha().toString(), venta.getCliente().getCedula());
    }

    public Venta ToEntidad(VentaDto dto, Cliente cliente, Producto[] productos, int[] cantidades, double[] precios) throws ValorInvalido {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate fecha = LocalDate.parse(dto.getFecha(), formatter);
        return new Venta(dto.getId(), fecha, cliente, productos, cantidades, precios);
    }
}
