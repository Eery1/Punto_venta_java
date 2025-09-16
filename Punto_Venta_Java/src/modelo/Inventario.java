package modelo;

import java.util.ArrayList;
import java.util.List;

public class Inventario {
    
    private List<Producto> productos; // Lista que almacena los productos en el inventario
    
    public Inventario() {
        this.productos = new ArrayList<>();
    }

    // Método para agregar un producto al inventario
    public void agregarProducto(Producto producto) {
        // Busca si ya existe el producto por su código de barras
        for (Producto p : productos) {
            if (p.getCodigoBarras().equals(producto.getCodigoBarras())) {
                // Si el producto ya existe, sumamos la cantidad
                p.setExistencia(p.getExistencia() + producto.getExistencia());
                return;
            }
        }
        // Si el producto no existe, lo agregamos a la lista
        productos.add(producto);
    }

    // Método para eliminar una cantidad de un producto
    public void eliminarProducto(String codigoBarras, int cantidad) {
        for (Producto p : productos) {
            if (p.getCodigoBarras().equals(codigoBarras)) {
                if (p.getExistencia() >= cantidad) {
                    p.setExistencia(p.getExistencia() - cantidad);
                } else {
                    System.out.println("No hay suficiente cantidad del producto.");
                }
                return;
            }
        }
        System.out.println("Producto no encontrado.");
    }

    // Método para obtener todos los productos en el inventario
    public List<Producto> getProductos() {
        return productos;
    }

    // Método para buscar un producto por su código de barras
    public Producto buscarProducto(String codigoBarras) {
        for (Producto p : productos) {
            if (p.getCodigoBarras().equals(codigoBarras)) {
                return p;
            }
        }
        return null; // Retorna null si no encuentra el producto
    }

    // Método para mostrar todos los productos en el inventario
    public void mostrarInventario() {
        for (Producto p : productos) {
            System.out.println(p);
        }
    }

    // Método para obtener el total de productos en el inventario
    public int obtenerTotalProductos() {
        int total = 0;
        for (Producto p : productos) {
            total += p.getExistencia();
        }
        return total;
    }
}