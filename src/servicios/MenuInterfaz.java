package servicios;

public interface MenuInterfaz {

	
	/**
	 * Muestra el menú por pantalla para que el usuario pueda elegir una opción válida
	 * @author garci
	 */
	public void mostrarMenu();
	/**
	 * Recoger la opcion del usuario y la devuelve como tipo byte
	 * @return
	 */
	public byte recogerOpcion();
	/**
	 *Método que recoge las funciones principales del menú
	 * @return
	 */
	public boolean funcionarMenu(byte opcion);
	
		
}
