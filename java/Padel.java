package ENT_Codigo;

//CODIGO NORMAL
/*UNA TIENDA ONLINE SOBRE PADEL EN LA QUE REALIZAS LAS COMPRAS MEDIANTE SALDO
 *Y PUEDES CREAR CUENTA E INICIAR SESION (+20€ POR REGISTRARSE)
 *RECIBIR DESCUENTOS POR PRECIO DE COMPRA
 */
public class Padel {
	private String usuario;
	private String contrasena;//Cambiamos contraseña por contrasena para evitar errores 01-12-26
	private float saldo;
	private int total;

	public Padel() {
		this.usuario = ("");
		this.contrasena = ("");//Cambiamos contraseña por contrasena para evitar errores 01-12-26
		this.saldo = 0;
		this.total = 0;
	}

	public Padel(String usuario, String contrasena, float saldo) {//Cambiamos contraseña por contrasena para evitar errores 01-12-26
		this.usuario = usuario;
		this.contrasena = contrasena;//Cambiamos contraseña por contrasena para evitar errores 01-12-26
		this.saldo = saldo + 20;
	}

	public void removeSaldo(float saldo) {
		this.saldo -= saldo;
	}

	public void addSaldo(float saldo) {
		this.saldo += saldo;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getContrasena() {//Cambiamos contraseña por contrasena para evitar errores 01-12-26
		return contrasena;//Cambiamos contraseña por contrasena para evitar errores 01-12-26
	}

	public void setContrasena(String contrasena) {//Cambiamos contraseña por contrasena para evitar errores 01-12-26
		this.contrasena = contrasena;//Cambiamos contraseña por contrasena para evitar errores 01-12-26
	}

	public float getSaldo() {
		return saldo;
	}

	public void setSaldo(float saldo) {
		this.saldo = saldo;
	}

	public int getTotal() {
		return total;
	}

	public void setTotal(int total) {
		this.total = total;
	}

	public String allInf() {
		return "Padel \nUsuario=" + usuario + "\nSaldo=" + saldo + "\nTotal= " + total;
	}

}
