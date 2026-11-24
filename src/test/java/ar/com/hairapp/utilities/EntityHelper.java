package ar.com.hairapp.utilities;

import java.util.Random;

import ar.com.hairapp.domain.Usuario;

public class EntityHelper {
	
	public static Random random = new Random(System.currentTimeMillis());
	public static final String EMAIL_PREFIJO = "mail_";
	public static final String VALID_EMAIL = "ejemplo1@gmail.com";
	
	public static Usuario createValidUser() {
		return new Usuario(VALID_EMAIL, "sdfsdfsf", "test1", "Horacio", "Fernandez");
	}

	public static String createRandomEmail() {
		return EMAIL_PREFIJO + random.nextInt() + "@dummy.com.ar";
	}
}
