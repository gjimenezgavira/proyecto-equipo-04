package ENT_Codigo;

//MAIN CÓDIGO NORMAL
import java.io.IOException;

/**
 * Programa principal de la tienda online de pádel.
 * <p>
 * Muestra un menú por consola para crear una cuenta, iniciar sesión, añadir saldo y comprar
 * productos del catálogo. Si el total de la compra supera el umbral de descuento se aplica
 * un descuento del 20 %.
 *
 * @author Equipo 04
 */
public class MainCódigoNormal {
	// Extract Constant 09-12-26: precios y descuento escritos como números sueltos pasan a constantes
	/** Precio en euros de la pala Bullpadel. */
	private static final int PRECIO_PALA = 120;
	/** Precio en euros del bote de 3 pelotas. */
	private static final int PRECIO_BOTE_PELOTAS = 6;
	/** Precio en euros de las zapatillas Asics. */
	private static final int PRECIO_ZAPATILLAS = 85;
	/** Total en euros a partir del cual se aplica el descuento. */
	private static final int UMBRAL_DESCUENTO = 150;
	/** Factor por el que se multiplica el total para aplicar un 20 % de descuento. */
	private static final float FACTOR_DESCUENTO = 0.80f;

	/**
	 * Ejecuta el programa: bucle del menú principal (crear cuenta, iniciar sesión,
	 * añadir saldo y comprar).
	 *
	 * @param args argumentos de la línea de comandos (no se usan)
	 * @throws IOException si falla la lectura del teclado
	 */
	public static void main(String[] args) throws IOException {
		int opcion = 0;
		int seguir = 0;
		float total = 0;// Corregido 08-12-26: cambiado de int a float para no perder decimales en los
						// descuentos
		float saldo = 0;
		String usuario = "";
		String contrasena = "";// Cambiamos contraseña por contrasena para evitar errores 01-12-26
		Padel cuentaPadel = null;// Corregido 08-12-26: no creamos la cuenta hasta que el usuario se registre
									// (evita sumar +20€ antes de tiempo)

		do {
			System.out.println("===================");
			System.out.println("1. Crear cuenta");
			System.out.println("2. Iniciar Sesión");
			System.out.println("===================");
			opcion = Padel.leerEntero("Eligé una opción:", 1, 2);

			if (opcion == 2 && cuentaPadel == null) {// Corregido 08-12-26: comprobamos si la cuenta ya fue creada
				System.out.println("Tienes Que Crear Una Cuenta Antes");
			} else if (opcion == 1) {
				usuario = Padel.leerString("Introduce El Usuario:");
				contrasena = Padel.leerString("Introduce La Contraseña:");
				saldo = Padel.leerFloat("Introduce el saldo inicial (+20€ de regalo por registro):");

				// Corregido 08-12-26: instanciamos la cuenta aquí para aplicar el bono de +20€
				// una sola vez al registrarse
				cuentaPadel = new Padel(usuario, contrasena, saldo);
				System.out.println("Cuenta creada. Saldo actual: " + cuentaPadel.getSaldo() + "€");
			} else {
				// Corregido 08-12-26: pedimos y validamos usuario y contraseña al iniciar
				// sesión
				String loginUsuario = Padel.leerString("Introduce El Usuario:");
				String loginContrasena = Padel.leerString("Introduce La Contraseña:");

				if (!loginUsuario.equals(cuentaPadel.getUsuario())
						|| !loginContrasena.equals(cuentaPadel.getContrasena())) {
					System.out.println("Usuario o contraseña incorrectos");
				} else {
					System.out.println("===================");
					System.out.println("1. Añadir Saldo");
					System.out.println("2. Comprar");
					System.out.println("==================");
					opcion = Padel.leerEntero("Eligé una opción:", 1, 2);

					if (opcion == 1) {
						saldo = Padel.leerFloat("Introduce El Saldo A Añadir:");
						cuentaPadel.addSaldo(saldo);
						System.out.println("Saldo actualizado: " + cuentaPadel.getSaldo() + "€");// Corregido 08-12-26:
																									// mostramos el
																									// saldo real de
																									// cuentaPadel
					} else {
						total = 0;// Corregido 08-12-26: reiniciamos total al iniciar una nueva compra
						do {
							System.out.println("====== CATÁLOGO =======");
							System.out.println("1. Pala Bullpadel 120€");
							System.out.println("2. Bote 3 Pelotas 6€");
							System.out.println("3. Zapatillas Asics 85€");
							System.out.println("=======================");
							opcion = Padel.leerEntero("Eligé una opción:", 1, 3);

							if (opcion == 1) {
								total += PRECIO_PALA;
							} else if (opcion == 2) {
								total += PRECIO_BOTE_PELOTAS;
							} else {
								total += PRECIO_ZAPATILLAS;
							}
							opcion = Padel.leerEntero("Desea Seguir Comprando Pulse 1 (0. No):", 0, 1);
						} while (opcion == 1);

						// Corregido 08-12-26: aplicamos el descuento del 20% fuera del bucle (antes
						// dividía entre 20 dentro del bucle)
						if (total > UMBRAL_DESCUENTO) {
							total *= FACTOR_DESCUENTO;
							System.out.println("¡Descuento del 20% aplicado por compra superior a 150€!");
						}
						cuentaPadel.setTotal(total);// Corregido 08-12-26: guardamos el total en el objeto cuentaPadel

						System.out.println("===== Menú =====");
						System.out.println("1. Realizar Compra");
						System.out.println("2. Salir");
						System.out.println("================");
						opcion = Padel.leerEntero("Eligé una opción:", 1, 2);

						if (opcion == 1) {
							System.out.println("Total: " + total + "€");
							System.out.println("Saldo: " + cuentaPadel.getSaldo() + "€");// Corregido 08-12-26:
																							// consultamos el saldo real
																							// del objeto

							// Corregido 08-12-26: lógica de pago corregida; comprobamos si hay saldo
							// suficiente y permitimos recargar si falta
							while (cuentaPadel.getSaldo() < total) {
								System.out.println(
										"Saldo insuficiente. Te faltan " + (total - cuentaPadel.getSaldo()) + "€");
								int recargar = Padel.leerEntero("¿Desea añadir saldo? (1. Sí / 0. Cancelar compra):", 0,
										1);
								if (recargar == 0) {
									break;
								}
								float extra = Padel.leerFloat("Introduce El Saldo A Añadir:");
								cuentaPadel.addSaldo(extra);
								System.out.println("Saldo actualizado: " + cuentaPadel.getSaldo() + "€");
							}

							if (cuentaPadel.getSaldo() >= total) {
								cuentaPadel.removeSaldo(total);
								System.out.println("Compra Realizada. Saldo restante: " + cuentaPadel.getSaldo() + "€");
								total = 0;
								cuentaPadel.setTotal(total);
							} else {
								System.out.println("Compra cancelada por saldo insuficiente");
							}
						} else {
							total = 0;// Corregido 08-12-26: reiniciamos total si se cancela la compra
							System.out.println("Compra cancelada");
						}
					}
				}
			}

			seguir = Padel.leerEntero("0. Volver al menú principal (1. Salir)", 0, 1);// Corregido 08-12-26: mensaje
																						// acorde al flujo del menú
																						// principal
		} while (seguir == 0);
		System.out.println("Hasta La Proxima");
	}
}
