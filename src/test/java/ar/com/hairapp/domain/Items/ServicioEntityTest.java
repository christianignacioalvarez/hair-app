package ar.com.hairapp.domain.Items;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ar.com.hairapp.domain.Items.Servicio;

public class ServicioEntityTest extends ItemCatalogoEntityTest<Servicio> {

	@Override
	protected Servicio crearEntidadValida(double precio) {
		return new Servicio(precio, null, null, null); //Terminar de completar
		
	}

	@Override
	protected void validarEntidadExitosa(Servicio servicio) {
		 //ACA VALIDAR TODAS LAS VALIDACIONES DE SERVICIO
		
	}
	
	

}
