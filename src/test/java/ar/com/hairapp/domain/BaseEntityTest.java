package ar.com.hairapp.domain;

import org.junit.jupiter.api.Test;

public abstract class BaseEntityTest <B extends Entidad>{
	
	@Test
	public void crearEntidadExitosa() {
		B entidad = crearEntidadValida();

		validarEntidadExitosa(entidad);
	}

	protected abstract B crearEntidadValida();
	
	protected abstract void validarEntidadExitosa(B entidad);


}
