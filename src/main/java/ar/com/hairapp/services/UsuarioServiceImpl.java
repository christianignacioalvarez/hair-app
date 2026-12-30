package ar.com.hairapp.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ar.com.hairapp.domain.Usuario;
import ar.com.hairapp.exceptions.MultipleUsersFoundException;
import ar.com.hairapp.repositories.UsuarioRepository;

@Service
public class UsuarioServiceImpl implements UsuarioService {

	@Autowired
	private UsuarioRepository repositorio;

	@Override
	public void guardar(Usuario usuario) {
		this.repositorio.save(usuario);
	}

	@Override
	public boolean existeUsuario(String email) {
		boolean existe = false;
		
		if(email != null) {
			List<Usuario> usuarios = this.repositorio.findByEmail(email);
			existe = !usuarios.isEmpty();
		}
		return false;
	}

	@Override
	public void registrar(String email, String password, String userName, String nombre, String apellido) {
		Usuario user = new Usuario(email, password, userName, nombre, apellido);
		
		repositorio.save(user);
	}

	//Si tiene sentido lanzar una excepcion para dejar en evidencia de que hay un error que debe corregirse 
	//No puede haber mas de un usuario con el mismo email
	@Override
	public Usuario obtener(String email) {
		List<Usuario> usuarios = this.repositorio.findByEmail(email);
		
		Usuario usuarioEncontrado = null;
		
		if(usuarios != null && !usuarios.isEmpty()) {
			if(usuarios.size() == 1) {
				usuarioEncontrado = usuarios.get(0);
			} else new MultipleUsersFoundException(email);
		}
			
		return usuarioEncontrado;

	}

	@Override
	public List<Usuario> listAll() {
		return this.repositorio.findAll();
	}
}
