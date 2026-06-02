package entidades;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import controladores.Inicio;

public class Ventas {

	public Ventas() {
		super();
		this.id = Inicio.idVentas++;
	}
	//Atributos
	private int id;
	private int importe;
	private LocalDateTime instanteVenta = LocalDateTime.now();
	
	//Getters y Setters
	public int getImporte() {
		return importe;
	}
	
	public void setImporte(int importe) {
		this.importe = importe;
	}
	public void setId(int id) {
		this.id = id;
	}
	
	public LocalDateTime getInstanteVenta() {
		return instanteVenta;
	}

	public void setInstanteVenta(LocalDateTime instanteVenta) {
		this.instanteVenta = instanteVenta;
	}
	@Override
	public String toString() {
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm:ss");
		String fechaFormateada = instanteVenta.format(formato);
		return "........\nVenta numero: " + id + "\nEuros: " + importe + "\nInstante de Compra: " + fechaFormateada;
	}
	
	
}
