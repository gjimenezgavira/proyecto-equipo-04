package ENT_Codigo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

//CODIGO NORMAL
/*UNA TIENDA ONLINE SOBRE PADEL EN LA QUE REALIZAS LAS COMPRAS MEDIANTE SALDO
 *Y PUEDES CREAR CUENTA E INICIAR SESION (+20€ POR REGISTRARSE)
 *RECIBIR DESCUENTOS POR PRECIO DE COMPRA
 */
public class Padel {
	private String usuario;
	private String contrasena;// Cambiamos contraseña por contrasena para evitar errores 01-12-26
	private float saldo;
	private float total;// Cambiamos int por float para que no se pierdan los decimales 08-12-26

	public Padel() {
		this.usuario = ("");
		this.contrasena = ("");// Cambiamos contraseña por contrasena para evitar errores 01-12-26
		this.saldo = 0;
		this.total = 0;
	}

	public Padel(String usuario, String contrasena, float saldo) {// Cambiamos contraseña por contrasena para evitar
																	// errores 01-12-26
		this.usuario = usuario;
		this.contrasena = contrasena;// Cambiamos contraseña por contrasena para evitar errores 01-12-26
		this.saldo = Math.max(0, saldo) + 20;// Corregido 08-12-26: aplicamos Math.max(0, saldo) para evitar saldo
												// inicial negativo
		this.total = 0;// Añadido 08-12-26: inicializamos total en este constructor también
	}

	public void removeSaldo(float saldo) {
		if (saldo > 0 && this.saldo >= saldo) {// Corregido 08-12-26: validamos que el importe sea positivo y haya saldo
												// suficiente
			this.saldo -= saldo;
		}
	}

	public void addSaldo(float saldo) {
		if (saldo > 0) {// Corregido 08-12-26: evitamos sumar saldos negativos o cero
			this.saldo += saldo;
		}
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getContrasena() {// Cambiamos contraseña por contrasena para evitar errores 01-12-26
		return contrasena;// Cambiamos contraseña por contrasena para evitar errores 01-12-26
	}

	public void setContrasena(String contrasena) {// Cambiamos contraseña por contrasena para evitar errores 01-12-26
		this.contrasena = contrasena;// Cambiamos contraseña por contrasena para evitar errores 01-12-26
	}

	public float getSaldo() {
		return saldo;
	}

	public void setSaldo(float saldo) {
		this.saldo = saldo;
	}

	public float getTotal() {// Cambiamos int por float para que no se pierdan los decimales 08-12-08
		return total;
	}

	public void setTotal(float total) {// Corregido 08-12-26: cambiado parámetro de int a float para no perder
										// decimales
		this.total = total;
	}

	public String allInf() {
		return "Padel \nUsuario=" + usuario + "\nSaldo=" + saldo + "\nTotal= " + total;
	}

	// ================= MÉTODOS DE LECTURA =================
	private static final BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	// Lee un texto no vacío
	public static String leerString(String mensaje) throws IOException {
		String texto;
		do {// Corregido 08-12-26: evitamos que el usuario introduzca un texto vacío o solo
			// espacios
			System.out.println(mensaje);
			texto = entrada.readLine();
			if (texto == null || texto.trim().isEmpty()) {
				System.out.println("El campo no puede estar vacío");
			}
		} while (texto == null || texto.trim().isEmpty());
		return texto;
	}

	// Lee un entero, repite hasta que sea válido
	public static int leerEntero(String mensaje) throws IOException {
		while (true) {
			try {
				System.out.println(mensaje);
				return Integer.parseInt(entrada.readLine());
			} catch (NumberFormatException e) {
				System.out.println("Opción No Valida");
			}
		}
	}

	// Lee un entero entre min y max (ambos incluidos)
	public static int leerEntero(String mensaje, int min, int max) throws IOException {
		int valor;
		do {
			valor = leerEntero(mensaje);
			if (valor < min || valor > max) {
				System.out.println("Opción No Valida");
			}
		} while (valor < min || valor > max);
		return valor;
	}

	// Lee un float válido (>= 0), repite hasta que sea válido
	public static float leerFloat(String mensaje) throws IOException {
		while (true) {
			try {
				System.out.println(mensaje);
				float valor = Float.parseFloat(entrada.readLine());
				if (Float.isFinite(valor) && valor >= 0) {// Corregido 08-12-26: rechazamos valores negativos, NaN o
															// Infinity
					return valor;
				}
				System.out.println("Opción No Valida");
			} catch (NumberFormatException e) {
				System.out.println("Opción No Valida");
			}
		}
	}

}
