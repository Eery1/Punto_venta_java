package modelo;

public class DetalleVenta {
	private String codigoBarras;
    private int cantidad;
    private double precio;

    

    public DetalleVenta(String codigoBarras, int cantidad, double precio) {
        this.codigoBarras = codigoBarras;
        this.cantidad = cantidad;
        this.precio = precio;
    }



	public String getCodigoBarras() {
		return codigoBarras;
	}



	public void setCodigoBarras(String codigoBarras) {
		this.codigoBarras = codigoBarras;
	}



	public int getCantidad() {
		return cantidad;
	}



	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}



	public double getPrecio() {
		return precio;
	}



	public void setPrecio(double precio) {
		this.precio = precio;
	}
    
    
	}
