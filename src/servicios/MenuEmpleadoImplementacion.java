package servicios;

import controladores.Inicio;

public class MenuEmpleadoImplementacion implements MenuInterfaz{
	EmpleadoImplementacion ei = new EmpleadoImplementacion();
	@Override
	public void mostrarMenu() {
		System.out.println("····························");
		System.out.println("···Menu Empleado············");
		System.out.println("1. Añadir Ventas············");
		System.out.println("2. Calcular Total de un Dia·");
		System.out.println("3. Volver···················");
		System.out.println("····························");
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
			ei.aniadirVenta();
			break;
		case 2:
			ei.calculoTotal();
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
