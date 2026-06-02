package servicios;

import controladores.Inicio;

public class MenuImplementacion implements MenuInterfaz{
MenuGestionImplementacion mgi = new MenuGestionImplementacion();
MenuEmpleadoImplementacion mei = new MenuEmpleadoImplementacion();
	@Override
	public void mostrarMenu() {
		System.out.println("··············");
		System.out.println("Menu Principal");
		System.out.println("1. Gestion····");
		System.out.println("2. Empleados··");
		System.out.println("3. Cerrar App·");
		System.out.println("··············");
	}

	@Override
	public byte recogerOpcion() {
		byte opcion = Inicio.sc.nextByte();
		return opcion;
	}

	@Override
	public boolean funcionarMenu(byte opcion) {
		boolean esCerrado = false;
		boolean esCerrado2 = false;
		boolean esCerrado3 = false;
		byte opcion2;
		byte opcion3;
		switch(opcion) {
		case 1:
			do {
			mgi.mostrarMenu();
			opcion2=mgi.recogerOpcion();
			esCerrado2=mgi.funcionarMenu(opcion2);
			}while(!esCerrado2);
			break;
		case 2:
			do {
				mei.mostrarMenu();
				opcion3=mei.recogerOpcion();
				esCerrado3=mei.funcionarMenu(opcion3);
				}while(!esCerrado3);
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
