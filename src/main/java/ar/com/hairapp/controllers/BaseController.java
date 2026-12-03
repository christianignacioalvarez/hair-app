package ar.com.hairapp.controllers;

public abstract class BaseController {
	protected final static String FORM_ATTRIBUTE = "form";
	
	protected String redirect(String path) {
		return "redirect:"+path;
	}
}
