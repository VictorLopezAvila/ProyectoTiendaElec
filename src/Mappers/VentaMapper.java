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
import java.util.List;

/**
 *
 * @author duvan
 */
public class VentaMapper {

    public VentaDto ToDto(Venta venta) {
        return new VentaDto(venta.getId(), venta.getFecha().toString(), venta.getCliente().getCedula());
    }

    public Venta toEntityFromList(
            VentaDto dto,
            Cliente cliente,
            List<Producto> productos,
            List<Integer> cantidades,
            List<Double> precios
    ) throws ValorInvalido {

        LocalDate fecha = LocalDate.parse(dto.getFecha());

        Producto[] arrProductos = productos.toArray(new Producto[0]);
        int[] arrCantidades = cantidades.stream().mapToInt(Integer::intValue).toArray();
        double[] arrPrecios = precios.stream().mapToDouble(Double::doubleValue).toArray();

        return new Venta(dto.getId(), fecha, cliente, arrProductos, arrCantidades, arrPrecios);
    }
}
