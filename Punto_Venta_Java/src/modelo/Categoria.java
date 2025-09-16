package modelo;

public class Categoria {
    private String nombre;
    private String descripcion;
    private String codigo;
    private String imagen;
    private String estado; // Nuevo atributo

    // Constructor con el nuevo atributo
   public Categoria(String nombre, String descripcion, String codigo, String imagen) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.codigo = codigo;
        this.imagen = imagen;
        
    }

    // Getters y setters para el nuevo atributo
    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    // Resto de los getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }
}
