package ar.com.hairapp.services;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import ar.com.hairapp.domain.Usuario;
import ar.com.hairapp.utilities.EntityHelper;

@SpringBootTest
@ActiveProfiles(value = "test")
public class UsuarioServiceTest {
	
	@Autowired
	private UsuarioService servicio;
	
	@Test
	public void saveUsuarioSuccess() {
		Usuario usuario = EntityHelper.createValidUser();
		
		servicio.guardar(usuario);
	}
}
