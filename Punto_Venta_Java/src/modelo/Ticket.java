package modelo;

import java.util.List;

public class Ticket {
    private int id;               
    private List<Producto> productos;  // Lista de productos asociados al ticket
    private double total;         // Total de la venta (precio total de los productos)
    private String fecha;         // Fecha de emisión del ticket

    // Constructor
    public Ticket(int id, List<Producto> productos, double total, String fecha) {
        this.id = id;
        this.productos = productos;
        this.total = total;
        this.fecha = fecha;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    // Método para calcular el total de la venta
    public void calcularTotal() {
        this.total = 0;
        for (Producto producto : productos) {
            this.total += producto.getPrecio() * producto.getExistencia();
        }
    }

    // Método para representar el ticket como una cadena (por ejemplo, para mostrarlo)
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Ticket ID: ").append(id).append("\n");
        sb.append("Fecha: ").append(fecha).append("\n");
        sb.append("Productos:\n");
        for (Producto producto : productos) {
            sb.append(producto.getNombre()).append(" - ").append(producto.getExistencia()).append(" x ").append(producto.getPrecio()).append("\n");
        }
        sb.append("Total: $").append(total).append("\n");
        return sb.toString();
    }
}