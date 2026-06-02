package entidades;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import controladores.Inicio;

public class Producto {
	
	
	public Producto() {
		super();
		this.id = Inicio.idProductos++;
	}
	private int id;
	private String nombre;
	private int cantidad;
	private LocalDate fechaEntrega;
	
	
	public int getId() {
		return id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getCantidad() {
		return cantidad;
	}
	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
	public LocalDate getFechaEntrega() {
		return fechaEntrega;
	}
	public void setFechaEntrega(LocalDate fechaEntrega) {
		this.fechaEntrega = fechaEntrega;
	}
	@Override
	public String toString() {
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		String fechaFormateada = fechaEntrega.format(formato);
		return "Producto: "+ nombre + "\nCantidad: " + cantidad + "unidades\nFecha de entrega desead: " + fechaFormateada;
	}
	
	

}
