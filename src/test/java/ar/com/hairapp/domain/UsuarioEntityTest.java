package ar.com.hairapp.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

import ar.com.hairapp.utilities.EntityHelper;

public class UsuarioEntityTest extends BaseEntityTest<Usuario>{
	
	@Override
	protected Usuario crearEntidadValida() {
		return EntityHelper.createValidUser();
	}

	@Override
	protected void validarEntidadExitosa(Usuario entidad) {
		assertEquals(EntityHelper.VALID_EMAIL, entidad.getEmail());
		assertNotNull(entidad.getUserName());
		assertNotNull(entidad.getNombre());
	}
	
	@Test
	public void testCrearUsuarioConMailNulo() {
		try{
			new Usuario(null, "sdfsdfsf", "test1", "Horacio", "Fernandez");
			fail("El usuario no deberia poder construirse con un email en nulo");
		}catch(IllegalArgumentException e) {
			assertEquals(Usuario.ERROR_EMAIL_OBLIGATORIO, e.getMessage());
		}
	}
	
	@Test
	public void testCrearUsuarioConEmailVacio() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> new Usuario("", "sdfsdfsf", "test1", "Horacio", "Fernandez"));
	
		assertEquals(Usuario.ERROR_EMAIL_OBLIGATORIO, ex.getMessage());
	}
	
	@Test
	public void testCrearUsuarioConEmailConCaracteresDeMas() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> new Usuario("ejemplo1@gmail.com".repeat(255), "sdfsdfsf", "test1", "Horacio", "Fernandez"));
	
		String mensajeEsperado = String.format(Usuario.ERROR_EMAIL_MAX_LONGITUD, Usuario.EMAIL_MAX_LENGHT);

	    assertEquals(mensajeEsperado, ex.getMessage());
	}
	
	@Test
	public void testCrearUsuarioConEmailInvalido() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> new Usuario("ejemplo1gmail.com", "sdfsdfsf", "test1", "Horacio", "Fernandez"));
	
		assertEquals(Usuario.ERROR_EMAIL_INVALID, ex.getMessage());
	}
	
	@Test
	public void testCrearUsuarioConPasswordNulo() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> new Usuario("ejemplo1@gmail.com", null, "test1", "Horacio", "Fernandez"));
	
		assertEquals(Usuario.ERROR_PASSWORD_OBLIGATORIO, ex.getMessage());
	}
	
	@Test
	public void testCrearUsuarioConPasswordVacio() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> new Usuario("ejemplo1@gmail.com", "", "test1", "Horacio", "Fernandez"));
	
		assertEquals(Usuario.ERROR_PASSWORD_OBLIGATORIO, ex.getMessage());
	}
	
	@Test
	public void testCrearUsuarioConPasswordConCaracteresDeMas() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> new Usuario("ejemplo1@gmail.com", "sdfsdfsf".repeat(255), "test1", "Horacio", "Fernandez"));
	
		String mensajeEsperado = String.format(Usuario.ERROR_PASSWORD_MAX_LONGITUD, Usuario.PASSWORD_MAX_LENGHT);

	    assertEquals(mensajeEsperado, ex.getMessage());
	}
	
	@Test
	public void testCrearUsuarioConUserNameNulo() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> new Usuario("ejemplo1@gmail.com", "sdfsdfsf", null, "Horacio", "Fernandez"));
	
		assertEquals(Usuario.ERROR_USERNAME_OBLIGATORIO, ex.getMessage());
	}
	
	@Test
	public void testCrearUsuarioConUserNameVacio() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> new Usuario("ejemplo1@gmail.com", "sdfsdfsf", "", "Horacio", "Fernandez"));
	
		assertEquals(Usuario.ERROR_USERNAME_OBLIGATORIO, ex.getMessage());
	}
	
	@Test
	public void testCrearUsuarioConUserNameConCaracteresDeMas() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> new Usuario("ejemplo1@gmail.com", "sdfsdfsf", "test1".repeat(50), "Horacio", "Fernandez"));
	
		String mensajeEsperado = String.format(Usuario.ERROR_USERNAME_MAX_LONGITUD, Usuario.USERNAME_MAX_LENGHT);

	    assertEquals(mensajeEsperado, ex.getMessage());
	}
	
	@Test
	public void testCrearUsuarioConNombreConCaracteresDeMas() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> new Usuario("ejemplo1@gmail.com", "sdfsdfsf", "test1", "Horacio".repeat(100), "Fernandez"));
	
		String mensajeEsperado = String.format(Usuario.ERROR_NAME_MAX_LONGITUD, Usuario.NAME_MAX_LENGHT);

	    assertEquals(mensajeEsperado, ex.getMessage());
	}
	
	@Test
	public void testCrearUsuarioConApellidoConCaracteresDeMas() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> new Usuario("ejemplo1@gmail.com", "sdfsdfsf", "test1", "Horacio", "Fernandez".repeat(100)));
	
		String mensajeEsperado = String.format(Usuario.ERROR_LASTNAME_MAX_LONGITUD, Usuario.LASTNAME_MAX_LENGHT);

	    assertEquals(mensajeEsperado, ex.getMessage());
	}

	
	
}
