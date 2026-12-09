package ENT_Codigo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

//CODIGO NORMAL
/**
 * Cuenta de una tienda online de pádel en la que las compras se realizan mediante saldo.
 * <p>
 * Permite crear una cuenta e iniciar sesión (+20 € de bono por registrarse) y recibir
 * descuentos según el precio de la compra. Además incluye métodos estáticos para leer
 * datos validados desde el teclado.
 *
 * @author Equipo 04
 */
public class Padel {
	// Extract Constant 09-12-26: el número suelto 20 se sustituye por una constante con nombre
	/** Bono en euros que se suma al saldo al registrarse. */
	private static final float BONO_REGISTRO = 20;

	/** Nombre de usuario de la cuenta. */
	private String usuario;
	/** Contraseña de la cuenta. */
	private String contrasena;// Cambiamos contraseña por contrasena para evitar errores 01-12-26
	/** Saldo disponible en euros. */
	private float saldo;
	/** Total en euros de la compra en curso. */
	private float total;// Cambiamos int por float para que no se pierdan los decimales 08-12-26

	/**
	 * Crea una cuenta vacía: sin usuario ni contraseña y con el saldo y el total a cero.
	 */
	public Padel() {
		this.usuario = ("");
		this.contrasena = ("");// Cambiamos contraseña por contrasena para evitar errores 01-12-26
		this.saldo = 0;
		this.total = 0;
	}

	/**
	 * Crea una cuenta nueva y le aplica el bono de registro. El saldo inicial nunca es negativo.
	 *
	 * @param usuario    nombre de usuario de la cuenta
	 * @param contrasena contraseña de la cuenta
	 * @param saldo      saldo inicial indicado por el usuario (si es negativo se toma como 0)
	 */
	public Padel(String usuario, String contrasena, float saldo) {// Cambiamos contraseña por contrasena para evitar
																	// errores 01-12-26
		this.usuario = usuario;
		this.contrasena = contrasena;// Cambiamos contraseña por contrasena para evitar errores 01-12-26
		this.saldo = Math.max(0, saldo) + BONO_REGISTRO;// Corregido 08-12-26: aplicamos Math.max(0, saldo) para evitar saldo
												// inicial negativo
		this.total = 0;// Añadido 08-12-26: inicializamos total en este constructor también
	}

	/**
	 * Resta un importe al saldo, solo si el importe es positivo y hay saldo suficiente.
	 *
	 * @param saldo importe a restar
	 */
	public void removeSaldo(float saldo) {
		if (saldo > 0 && this.saldo >= saldo) {// Corregido 08-12-26: validamos que el importe sea positivo y haya saldo
												// suficiente
			this.saldo -= saldo;
		}
	}

	/**
	 * Suma un importe al saldo, solo si el importe es positivo.
	 *
	 * @param saldo importe a sumar
	 */
	public void addSaldo(float saldo) {
		if (saldo > 0) {// Corregido 08-12-26: evitamos sumar saldos negativos o cero
			this.saldo += saldo;
		}
	}

	/**
	 * Devuelve el nombre de usuario.
	 *
	 * @return el nombre de usuario
	 */
	public String getUsuario() {
		return usuario;
	}

	/**
	 * Cambia el nombre de usuario.
	 *
	 * @param usuario nuevo nombre de usuario
	 */
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	/**
	 * Devuelve la contraseña de la cuenta.
	 *
	 * @return la contraseña
	 */
	public String getContrasena() {// Cambiamos contraseña por contrasena para evitar errores 01-12-26
		return contrasena;// Cambiamos contraseña por contrasena para evitar errores 01-12-26
	}

	/**
	 * Cambia la contraseña de la cuenta.
	 *
	 * @param contrasena nueva contraseña
	 */
	public void setContrasena(String contrasena) {// Cambiamos contraseña por contrasena para evitar errores 01-12-26
		this.contrasena = contrasena;// Cambiamos contraseña por contrasena para evitar errores 01-12-26
	}

	/**
	 * Devuelve el saldo actual de la cuenta.
	 *
	 * @return el saldo en euros
	 */
	public float getSaldo() {
		return saldo;
	}

	/**
	 * Establece directamente el saldo de la cuenta.
	 *
	 * @param saldo nuevo saldo en euros
	 */
	public void setSaldo(float saldo) {
		this.saldo = saldo;
	}

	/**
	 * Devuelve el total de la compra en curso.
	 *
	 * @return el total en euros
	 */
	public float getTotal() {// Cambiamos int por float para que no se pierdan los decimales 08-12-26
		return total;
	}

	/**
	 * Establece el total de la compra en curso.
	 *
	 * @param total nuevo total en euros
	 */
	public void setTotal(float total) {// Corregido 08-12-26: cambiado parámetro de int a float para no perder
										// decimales
		this.total = total;
	}

	/**
	 * Muestra toda la información de la cuenta.
	 *
	 * @return un texto con el usuario, el saldo y el total
	 */
	public String allInf() {
		return "Padel \nUsuario=" + usuario + "\nSaldo=" + saldo + "\nTotal= " + total;
	}

	// ================= MÉTODOS DE LECTURA =================
	/** Lector de teclado compartido por todos los métodos de lectura. */
	private static final BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	/**
	 * Lee un texto por teclado y repite la pregunta hasta que no esté vacío ni sea solo espacios.
	 *
	 * @param mensaje texto que se muestra al usuario
	 * @return el texto introducido
	 * @throws IOException si falla la lectura del teclado
	 */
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

	/**
	 * Lee un número entero por teclado y repite la pregunta hasta que el dato sea válido.
	 *
	 * @param mensaje texto que se muestra al usuario
	 * @return el número entero introducido
	 * @throws IOException si falla la lectura del teclado
	 */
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

	/**
	 * Lee un número entero por teclado y repite la pregunta hasta que esté entre min y max.
	 *
	 * @param mensaje texto que se muestra al usuario
	 * @param min     valor mínimo permitido (incluido)
	 * @param max     valor máximo permitido (incluido)
	 * @return el número entero válido introducido
	 * @throws IOException si falla la lectura del teclado
	 */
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

	/**
	 * Lee un número decimal por teclado y repite la pregunta hasta que sea finito y no negativo.
	 *
	 * @param mensaje texto que se muestra al usuario
	 * @return el número decimal válido introducido
	 * @throws IOException si falla la lectura del teclado
	 */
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
