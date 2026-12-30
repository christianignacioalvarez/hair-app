package ar.com.hairapp.forms;

import ar.com.hairapp.domain.Usuario;

public class RegistracionForm {
	private String email;
	private String password;
	private String userName;
	private String nombre;
	private String apellido;
	
	
	public void setEmail(String email) {
		this.email = email;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public void setApellido(String apellido) {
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
	
	public int getEmailMaxLenght() {
		return Usuario.EMAIL_MAX_LENGHT;
	}
	
}
