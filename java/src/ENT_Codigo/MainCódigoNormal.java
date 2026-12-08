package ENT_Codigo;

//MAIN CÓDIGO NORMAL
import java.io.IOException;

public class MainCódigoNormal {
	public static void main(String[] args) throws IOException {
		int opcion = 0;
		int seguir = 0;
		int total = 0;
		float saldo = 0;
		String usuario = "";
		String contrasena = "";//Cambiamos contraseña por contrasena para evitar errores 01-12-26
		Padel cuentaPadel = new Padel(usuario, contrasena, saldo);

		do {
			System.out.println("===================");
			System.out.println("1. Crear cuenta");
			System.out.println("2. Iniciar Sesión");
			System.out.println("===================");
			opcion = Padel.leerEntero("Eligé una opción:", 1, 2);

			if (opcion == 2 && usuario.isEmpty()) {
				System.out.println("Tienes Que Crear Una Cuenta Antes");
			} else if (opcion == 1) {
				usuario = Padel.leerString("Introduce El Usuario:");
				cuentaPadel.setUsuario(usuario);

				contrasena = Padel.leerString("Introduce La Contraseña:");
				cuentaPadel.setContrasena(contrasena);

				saldo = Padel.leerFloat("Introduce el saldo Actual(+20 Por Registro):");
				cuentaPadel.addSaldo(saldo);
			} else {
				System.out.println("===================");
				System.out.println("1. Añadir Saldo");
				System.out.println("2. Comprar");
				System.out.println("==================");
				opcion = Padel.leerEntero("Eligé una opción:", 1, 2);

				if (opcion == 1) {
					saldo = Padel.leerFloat("Introduce El Saldo A Añadir:");
					cuentaPadel.addSaldo(saldo);
				} else {
					do {
						System.out.println("====== CATÁLOGO =======");
						System.out.println("1. Pala Bullpadel 120€");
						System.out.println("2. Bote 3 Pelotas 6€");
						System.out.println("3. Zapatillas Asics 85€");
						System.out.println("=======================");
						opcion = Padel.leerEntero("Eligé una opción:", 1, 3);

						if (opcion == 1) {
							total += 120;
						} else if (opcion == 2) {
							total += 6;
						} else {
							total += 85;
						}
						if (total > 150) {
							total /= 20;
						}
						opcion = Padel.leerEntero("Desea Seguir Comprando Pulse 1 (0. No):", 0, 1);
					} while (opcion == 1);

					System.out.println("===== Menú =====");
					System.out.println("1. Realizar Compra");
					System.out.println("2. Salir");
					System.out.println("================");
					opcion = Padel.leerEntero("Eligé una opción:", 1, 2);

					if (opcion == 1) {
						System.out.println("Total: " + total);
						System.out.println("Saldo: " + saldo);
						saldo = Padel.leerFloat("Introduce La Cantidad A Desembolsar");
						if (saldo == total) {
							System.out.println("Compra Realizada");
							saldo -= total;
							cuentaPadel.setSaldo(saldo);
						} else {
							System.out.println("Total: " + total);
							System.out.println("Saldo: " + saldo);
							saldo = Padel.leerFloat("Añade Saldo O Introduce La Cantidad Adecuada");
							cuentaPadel.setSaldo(saldo);
						}
					} else {
						System.out.println("Hasta La Proxima");
					}
				}
			}

			seguir = Padel.leerEntero("0. Si Desea Seguir Comprando (1. Salir)", 0, 1);
		} while (seguir == 0);
		System.out.println("Hasta La Proxima");
	}
}