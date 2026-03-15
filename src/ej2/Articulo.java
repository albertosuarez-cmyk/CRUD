package ej2;

public class Articulo {

	private String codigo;
	private String nombre;
	private double precioCompra;
	private double precioVenta;
	private int stock;

	public Articulo(String codigo, String nombre, double pCompra, double pVenta, int stock) {
		setCodigo(codigo);
		setNombre(nombre);
		setPrecioCompra(pCompra);
		setPrecioVenta(pVenta);
		setStock(stock);
	}

	// Getters y Setters
	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getPrecioCompra() {
		return precioCompra;
	}

	public void setPrecioCompra(double p) {
		this.precioCompra = p;
	}

	public double getPrecioVenta() {
		return precioVenta;
	}

	public void setPrecioVenta(double p) {
		this.precioVenta = p;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	@Override
	public String toString() {
		return String.format("Cód: %-5s | Nombre: %-15s | P.Compra: %6.2f | P.Venta: %6.2f | Stock: %d", codigo, nombre,
				precioCompra, precioVenta, stock);
	}

}
