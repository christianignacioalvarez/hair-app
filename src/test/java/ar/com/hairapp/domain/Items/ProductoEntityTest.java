package ar.com.hairapp.domain.Items;

import ar.com.hairapp.domain.Items.Producto;

public class ProductoEntityTest extends ItemCatalogoEntityTest<Producto> {

	@Override
	protected Producto crearEntidadValida(double precio) {
		return new Producto(precio, null, null, null, precio, precio, null);
	}

	@Override
	protected void validarEntidadExitosa(Producto entidad) {
		// TODO Auto-generated method stub ACA GENERAR TODAS LAS VALIDACIONES DE PRODUCTO
		
	}

}
