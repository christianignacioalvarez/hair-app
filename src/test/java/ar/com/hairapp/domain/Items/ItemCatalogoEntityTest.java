package ar.com.hairapp.domain.Items;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

import ar.com.hairapp.domain.BaseEntityTest;
import ar.com.hairapp.domain.Items.ItemCatalogo;

public abstract class ItemCatalogoEntityTest <IC extends ItemCatalogo> extends BaseEntityTest<IC>{
	
	protected final static double DEFAULT_PRECIO = 20000;
	
	@Override
	protected IC crearEntidadValida() {
		return crearEntidadValida(DEFAULT_PRECIO);
	}
	
	protected abstract IC crearEntidadValida(double precio);
	
	protected abstract void validarEntidadExitosa(IC entidad);
	
	 //Todo: Terminar test ItemCatalogo
	@Test
	public void testCrearItemTurnoExitosamente() {
		IC itemCatalogo = crearEntidadValida(20000);
		
		assertNotNull(itemCatalogo.getPrecio());
		assertEquals(DEFAULT_PRECIO,itemCatalogo.getPrecio());
		validarEntidadExitosa(itemCatalogo);
	};
}
