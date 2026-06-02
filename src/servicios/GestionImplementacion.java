package servicios;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import controladores.Inicio;
import entidades.Producto;
import entidades.Ventas;

/**
 * Clase de Implementacion de la parte de gestión donde se encuentra la implemenación de los métodos necesarios
 */
public class GestionImplementacion {
	/**
	 * Método que muestra las ventas de un dia por pantalla
	 * y genera un archivo con la fecha y un listado de estas
	 * 	 
	 */
	public void mostrarVentas(){
		Inicio.sc.nextLine();
		System.out.println("Introduzca la fecha del dia que desa mostrar las Ventas: (dd-MM-yyyy)");
		String dia = Inicio.sc.nextLine();
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		LocalDate fechaDia = LocalDate.parse(dia, formato);
		ArrayList<String> listaVentasDia = new ArrayList<>();
		for(Ventas v: Inicio.listaVentas) {
			if(fechaDia.equals(v.getInstanteVenta().toLocalDate())) {
				System.out.println(v);
				listaVentasDia.add(v.toString());
			}
		}
		if(!listaVentasDia.isEmpty()) {
		DateTimeFormatter formatoArchivo = DateTimeFormatter.ofPattern("ddMMyyyy");
		String fechaArchivo = fechaDia.format(formatoArchivo);
		Path ruta = Path.of("ficheros", fechaArchivo+".txt");
		try {
			Files.write(ruta, listaVentasDia);
			System.out.println("Creado el archivo "+fechaArchivo+".txt");
		}catch(IOException e) {
			System.out.println("No se ha podido generar o escrivir el archivo, revisa la ruta");
		}
		}else {
			System.out.println("No hay ventas registrada ese día");
		}
	}
	public void crearPedido() {
		ArrayList<Producto> pedido = new ArrayList<>();
		boolean haTerminado = false;
		boolean haRespondidoBien = false;
		do {
			
			Inicio.sc.nextLine();
			//Nombre
			System.out.println("Introduzca el nombre del producto ");
			String nombre = Inicio.sc.nextLine();
			//Cantidad
			System.out.println("Introduzca la cantidad de este producto que desea pedir ");
			int cantidad = Inicio.sc.nextInt();
			//Fecha
			System.out.println("Introduzca la de entrega deseada en el siguienmte formato: (dd-MM-yyyy)");
			String fechaStr = Inicio.sc.next();
			
			DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-MM-yyyy");
			LocalDate fechaEntrega = LocalDate.parse(fechaStr, formato);
			Producto nuevoProducto = new Producto();
			
			nuevoProducto.setNombre(nombre);
			nuevoProducto.setCantidad(cantidad);
			nuevoProducto.setFechaEntrega(fechaEntrega);
			
			pedido.add(nuevoProducto);
			do {
				Inicio.sc.nextLine();
			System.out.println("¿Desea añadir algún producto más? (s/n)");
			String opcion = Inicio.sc.next();
			
			switch(opcion) {
			case "s":
				haRespondidoBien=true;
				break;
			case "n":
				haTerminado=true;
				haRespondidoBien=true;
				break;
				default:
					System.out.println("Responda solo con 's' o 'n' ");
					break;
			}
			}while(!haRespondidoBien);
		}while(!haTerminado);
		
		if(!pedido.isEmpty()) {
			for(Producto p: pedido) {
				System.out.println(p);
			}
		}
	}

}
