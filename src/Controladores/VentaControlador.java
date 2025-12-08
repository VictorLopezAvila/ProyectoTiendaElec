/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controladores;

import Daos.ClienteDao;
import Daos.DetalleVentaDao;
import Daos.ProductoDao;
import Daos.VentaDao;
import Dtos.ClienteDto;
import Dtos.DetalleVentaDto;
import Dtos.ProductoDto;
import Dtos.VentaDto;
import Entidades.Cliente;
import Entidades.Producto;
import Entidades.Venta;
import Mappers.ClienteMapper;
import Mappers.ProductoMapper;
import Mappers.VentaMapper;
import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author duvan
 */
public class VentaControlador {
    private VentaDao ventaDao;
    private DetalleVentaDao detalleDao;
    private ClienteDao clienteDao;
    private ProductoDao productoDao;
    private VentaMapper ventaMapper;
    private ClienteMapper clienteMapper;
    private ProductoMapper productoMapper;

    public VentaControlador() {
        this.ventaDao = new VentaDao();
        this.detalleDao = new DetalleVentaDao();
        this.clienteDao = new ClienteDao();
        this.productoDao = new ProductoDao();
        this.ventaMapper = new VentaMapper();
        this.clienteMapper = new ClienteMapper();
        this.productoMapper = new ProductoMapper();
    }
    
    public void archivarVenta(Cliente cliente, List<Producto> productos, List<Integer> cantidades, List<Double> precios, String rutaFacturaPdf) throws Exception {
        Venta venta = new Venta(generarIdVenta(), LocalDate.now(), cliente,
                productos.toArray(new Producto[0]), cantidades.stream().mapToInt(Integer::intValue).toArray(),
                precios.stream().mapToDouble(Double::doubleValue).toArray()
        );

        VentaDto ventaDto = ventaMapper.ToDto(venta);
        ventaDao.guardar(ventaDto);

        int idVenta = ventaDto.getId();

        for (int i = 0; i < productos.size(); i++) {
            DetalleVentaDto detDto = new DetalleVentaDto(
                    0, 
                    idVenta,
                    productos.get(i).getId(),
                    cantidades.get(i),
                    precios.get(i)
            );
            detalleDao.guardar(detDto);

            ProductoDto prodDto = productoMapper.ToDto(productos.get(i));
        }

        // 4. Aumentar compras realizadas del cliente
        cliente.RealizarCompra();
        ClienteDto cliDto = clienteMapper.ToDto(cliente);
        clienteDao.actualizar(cliDto);

        // 5. Generar factura PDF
        venta.guardarFacturaComoPdf(rutaFacturaPdf);
    }

    private int generarIdVenta() {
        // versión sencilla para el proyecto
        return (int) (System.currentTimeMillis() & 0xfffffff);
    }
}
