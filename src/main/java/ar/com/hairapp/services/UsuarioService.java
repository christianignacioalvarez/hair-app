package ar.com.hairapp.services;

import java.util.List;

import ar.com.hairapp.domain.Usuario;

public interface UsuarioService {
	
	public void guardar(Usuario usuario);
	
	public boolean existeUsuario(String email);
	
	public void registrar(String email, String password, String userName, String nombre, String apellido);

	public Usuario obtener(String email);
	
	public List<Usuario> listAll();
}
