package servicios;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.NoSuchElementException;

import controladores.Inicio;
import entidades.Ventas;

public class EmpleadoImplementacion {

	public void aniadirVenta() {
		Inicio.sc.nextLine();
		System.out.println("Introduzca el importe de la venta: ");
		int importe = Inicio.sc.nextInt();
		Ventas nuevaVenta = new Ventas();
		nuevaVenta.setImporte(importe);
		Inicio.listaVentas.add(nuevaVenta);
	}

	public void calculoTotal() {
		Inicio.sc.nextLine();
		System.out.println("Introduzca la fecha del dia que desa calcular (dd-MM-yyyy)");
		String dia = Inicio.sc.nextLine();
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		LocalDate fechaDia = LocalDate.parse(dia, formato);
		ArrayList<Ventas> listaVentasDia = new ArrayList<>();
		int total = 0;

		for (Ventas v : Inicio.listaVentas) {
			if (fechaDia.equals(v.getInstanteVenta().toLocalDate())) {
				total += v.getImporte();
				listaVentasDia.add(v);
			}
		}
		
		if (!listaVentasDia.isEmpty()) {
			
		LocalDateTime primeraVenta = listaVentasDia.getFirst().getInstanteVenta();
		LocalDateTime ultimaVenta = listaVentasDia.getLast().getInstanteVenta();
		Duration duracion = Duration.between(primeraVenta, ultimaVenta);
		Integer horas = duracion.toHoursPart();
		Integer minutos = duracion.toMinutesPart();
		Integer segundos = duracion.toSecondsPart();
		
			System.out.println("Total ventas: " + total + " euros\nDuración: " + horas + " horas, " + minutos
					+ " minutos, " + segundos + " segundos");
		} else {
			System.out.println("No hay ventas registradas ese dia");
		}
	}
}
