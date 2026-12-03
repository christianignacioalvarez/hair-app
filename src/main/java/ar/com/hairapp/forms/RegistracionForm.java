package ar.com.hairapp.forms;

public class RegistracionForm {
	private String email;
	private String password;
	private String userName;
	private String nombre;
	private String apellido;
	
	private void setEmail(String email) {
		this.email = email;
	}
	private void setPassword(String password) {
		this.password = password;
	}
	private void setUserName(String userName) {
		this.userName = userName;
	}
	private void setNombre(String nombre) {
		this.nombre = nombre;
	}
	private void setApellido(String apellido) {
		this.apellido = apellido;
	}
	public String getEmail() {
		return email;
	}
	public String getPassword() {
		return password;
	}
	public String getUserName() {
		return userName;
	}
	public String getNombre() {
		return nombre;
	}
	public String getApellido() {
		return apellido;
	}
	
	
}
