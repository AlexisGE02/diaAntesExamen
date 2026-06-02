package controladores;

import java.util.ArrayList;
import java.util.Scanner;

import entidades.Ventas;
import servicios.MenuImplementacion;

public class Inicio {
	
public static Scanner sc = new Scanner(System.in);
public static int idVentas = 1;
public static int idProductos = 1;
public static ArrayList<Ventas> listaVentas = new ArrayList<>();
public static MenuImplementacion mi = new MenuImplementacion();

	public static void main(String[] args) {
		boolean esCerrado= false;
		byte opcion;
			do {
				mi.mostrarMenu();
				opcion=mi.recogerOpcion();
				esCerrado=mi.funcionarMenu(opcion);
			}while(!esCerrado);
	}

}
