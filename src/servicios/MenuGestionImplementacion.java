package servicios;

import controladores.Inicio;

public class MenuGestionImplementacion implements MenuInterfaz{
GestionImplementacion gi = new GestionImplementacion();
	@Override
	public void mostrarMenu() {
		System.out.println("·····················");
		System.out.println("···Menu Gestión······");
		System.out.println("1. Mostrar Ventas····");
		System.out.println("2. Crear pedido······");
		System.out.println("3. Volver············");
		System.out.println("·····················");
	}

	@Override
	public byte recogerOpcion() {
		byte opcion = Inicio.sc.nextByte();
		return opcion;
	}

	@Override
	public boolean funcionarMenu(byte opcion) {
		boolean esCerrado = false;
		switch(opcion) {
		case 1:
			gi.mostrarVentas();
			break;
		case 2:
			gi.crearPedido();
			break;
		case 3:
			esCerrado = true;
			break;
			default:
				System.out.println("Opción no válida");
		}
		return esCerrado;
	}

}
