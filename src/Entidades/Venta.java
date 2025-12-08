/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import Excepciones.ValorInvalido;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

/**
 *
 * @author duvan
 */
public class Venta {
    private int Id;
    private LocalDate Fecha;
    private Cliente Cliente;
    private Producto[] ProductosVendidos;
    private int[] CantidadProd;
    private double[] PrecioProd;
    private double Subtotal;
    private final double Impuesto=1.13;
    private double Total;

    public int getId() {return Id;}
    public LocalDate getFecha() {return Fecha;}
    public Cliente getCliente() {return Cliente;}
    public Producto[] getProductosVendidos() {return ProductosVendidos;}
    public int[] getCantidadProd() {return CantidadProd;}
    public double[] getPrecioProd() {return PrecioProd;}
    public double getSubtotal() {return Subtotal;}
    public double getImpuesto() {return Impuesto;}
    public double getTotal() {return Total;}

    public void ActualizarVectore(Producto[] Productos,int[] Cantidad,double[] Precio) throws ValorInvalido{
        ValidarVectores(Productos, Cantidad, Precio);
        this.ProductosVendidos = Productos;
        this.CantidadProd = Cantidad;
        this.PrecioProd = Precio;
    }

    public Venta(int Id, LocalDate Fecha, Cliente Cliente, Producto[] ProductosVendidos, int[] CantidadProd, double[] PrecioProd) throws ValorInvalido {
        ValidarId(Id);
        this.Id = Id;
        ValidarFecha(Fecha);
        this.Fecha = Fecha;
        ValidarCliente(Cliente);
        this.Cliente = Cliente;
        ValidarVectores(ProductosVendidos,CantidadProd,PrecioProd);
        this.ProductosVendidos = ProductosVendidos;
        this.CantidadProd = CantidadProd;
        this.PrecioProd = PrecioProd;
        Calcular();
    }
    
    private void ValidarId(int id) throws ValorInvalido{
        if(id<0){
            throw new ValorInvalido("El valor Id debe ser mayor a 0");
        }
    }
    
    private void ValidarFecha(LocalDate fecha) throws ValorInvalido{
        if (fecha == null) {
            throw new ValorInvalido("La fecha no puede estar vacía");
        }
        if(fecha.isAfter(LocalDate.now())){
            throw new ValorInvalido("La fecha no puede ser futura"); 
        }
        
    }
    
    private void ValidarCliente(Cliente cliente) throws ValorInvalido{
        if(cliente==null){
            throw new ValorInvalido("El cliente no puede ser un valor nulo");
        }
    }
    
    private void ValidarVectores(Producto[] productos,int[] cantidad,double[] precio) throws ValorInvalido {
        if (productos == null) {
            throw new ValorInvalido("El vector de productos vendidos no puede ser nulo");
        }
        if (cantidad == null) {
            throw new ValorInvalido("El vector de cantidades no puede ser nulo");
        }
        if (precio == null) {
            throw new ValorInvalido("El vector de precios no puede ser nulo");
        }

        if (productos.length != cantidad.length || productos.length != precio.length) {
            throw new ValorInvalido("Los vectores de productos, cantidades y precios deben tener la misma longitud");
        }
     
        if (productos.length == 0) {
            throw new ValorInvalido("Debe haber al menos menos un producto vendido");
        }
        
        for (int i = 0; i < productos.length; i++) {
            if (productos[i] == null) {
                throw new ValorInvalido("Hay un producto nulo en la lista de productos vendidos (posición " + (i + 1) + "");
            }
            String nombreProd = productos[i].getNombre();
            if (cantidad[i] <= 0) {
                throw new ValorInvalido("La cantidad del producto " + nombreProd + " debe ser mayor que cero");
            }
            if (precio[i] <= 0) {
                throw new ValorInvalido("El precio del producto " + nombreProd + " debe ser mayor que cero");
            }
        }
    }
    
    public void Calcular(){
        double SubtotalVariable=0.0;
        for (int i = 0; i < ProductosVendidos.length; i++) {
            SubtotalVariable = SubtotalVariable+PrecioProd[i]*CantidadProd[i];
        }
        this.Subtotal=SubtotalVariable;
        this.Total= SubtotalVariable * Impuesto;
    }
    
    private String GenerarDetalleProductos() {//Guarda la información de los vectores
        String detalle = "";

        for (int i = 0; i < ProductosVendidos.length; i++) {
            Producto p = ProductosVendidos[i];
            int cantidad = CantidadProd[i];
            double precioUnitario = PrecioProd[i];
            double totalLinea = cantidad * precioUnitario;

            detalle += "  - " + p.getNombre()
                    + " (x" + cantidad + ")  ¢"
                    + String.format("%.2f", precioUnitario)
                    + " c/u  =>  ¢"
                    + String.format("%.2f", totalLinea)
                    + "\n";
        }

        return detalle;
    }
 
    public String GenerarInfoFactura() {//Toda la info que ocupa una factura
        String detalleProductos = GenerarDetalleProductos();
        double montoImpuesto = Subtotal * (Impuesto - 1);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String fechaFormateada = Fecha.format(formatter);

        return String.format(
                "Fecha: %s%n"
                + "Cliente: %s%n"
                + "%n"
                + "Productos vendidos:%n"
                + "%s%n"
                + "Subtotal: ¢%.2f%n"
                + "Impuesto (%.0f%%): ¢%.2f%n"
                + "Total: ¢%.2f%n",
                fechaFormateada,
                Cliente.GenerarNombreCompleto(),
                detalleProductos,
                Subtotal,
                (Impuesto - 1) * 100,
                montoImpuesto,
                Total
        );
    }

    private String generarNombreArchivoFactura() { //Nombre de cada archivo .pdf
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
        String fechaStr = Fecha.format(formatter);

        String nombreCliente = Cliente.GenerarNombreCompleto();
        nombreCliente = nombreCliente.trim().replace(" ", "_");
        nombreCliente = nombreCliente.replaceAll("[^a-zA-Z0-9_\\-]", "");

        return nombreCliente + "-" + fechaStr + ".pdf";
    }

    private void guardarFacturaComoPdf(String rutaArchivo) throws IOException {
        String contenido = GenerarInfoFactura();

        try (PDDocument documento = new PDDocument()) {
            PDPage pagina = new PDPage();
            documento.addPage(pagina);

            try (PDPageContentStream contenidoPdf = new PDPageContentStream(documento, pagina)) {
                contenidoPdf.beginText();
                contenidoPdf.setFont(new PDType1Font(Standard14Fonts.FontName.COURIER), 12);
                contenidoPdf.newLineAtOffset(50, 750); // margen

                String[] lineas = contenido.split("\n");
                for (String linea : lineas) {
                    contenidoPdf.showText(linea);
                    contenidoPdf.newLineAtOffset(0, -15); // bajar 15 puntos
                }

                contenidoPdf.endText();
            }

            documento.save(rutaArchivo);
        }
    }

}
