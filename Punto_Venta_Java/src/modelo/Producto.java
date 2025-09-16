package modelo;

public class Producto {
    private int id; // Cambié el tipo de id a int
    private String codigoBarras;
    private String nombre;
    private double precio;
    private int existencia;
    private String categoria;
    private String proveedor;
    private String ubicacion;

    public Producto(String codigoBarras, String nombre, double precio, int existencia, String categoria, String proveedor, String ubicacion) {
        this.codigoBarras = codigoBarras;
        this.nombre = nombre;
        this.precio = precio;
        this.existencia = existencia;
        this.categoria = categoria;
        this.proveedor = proveedor;
        this.ubicacion = ubicacion;
    }

    // Constructor modificado para incluir id como int
    public Producto(int id, String codigoBarras, String nombre, double precio, int cantidad, String categoria, String proveedor, String ubicacion) {
        this.id = id;
        this.codigoBarras = codigoBarras;
        this.nombre = nombre;
        this.precio = precio;
        this.existencia = existencia;
        this.categoria = categoria;
        this.proveedor = proveedor;
        this.ubicacion = ubicacion;
    }

    // Constructor vacío
    public Producto() {}

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigoBarras() {
        return codigoBarras;
    }

    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getExistencia() {
        return existencia;
    }

    public void setExistencia(int cantidad) {
        this.existencia = existencia;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getProveedor() {
        return proveedor;
    }

    public void setProveedor(String proveedor) {
        this.proveedor = proveedor;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }
}
