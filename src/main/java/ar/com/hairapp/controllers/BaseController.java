package ar.com.hairapp.controllers;

public abstract class BaseController {
	protected final static String FORM_ATTRIBUTE = "form"; //Cualquier controlador que necesite enviar un formulario a la vista va a poder utilizar esta referencia
	protected final static String LIST_ATTRIBUTE = "listado"; //Cualquier controlador que necesite enviar una lista a la vista va a poder utilizar esta referencia

	
	protected String redirect(String path) {
		return "redirect:"+path;
	}
}
