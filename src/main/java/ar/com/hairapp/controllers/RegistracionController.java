package ar.com.hairapp.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import ar.com.hairapp.forms.RegistracionForm;
import ar.com.hairapp.services.UsuarioService;
import ar.com.hairapp.validators.RegistracionFormValidator;

@Controller
public class RegistracionController extends BaseController{
	public static final String REGISTRACION_URL = "/registracion";
	public static final String REGISTRO_URL = "/registro";
	public static final String REGISTRACION_VIEW = "registracion";
	
	@Autowired
	private UsuarioService servicio;
	
	@Autowired
	private RegistracionFormValidator validador;

	// Conecta el DataBinder del objeto "form" con el validador de registracion
	@InitBinder(value = FORM_ATTRIBUTE)
	void initFormValidator(WebDataBinder binder) {
		binder.addValidators(this.validador);
	}

	
	@GetMapping(value = REGISTRACION_URL)
	public String init(Model model) {
		model.addAttribute(FORM_ATTRIBUTE, new RegistracionForm());
		return REGISTRACION_VIEW;
	}
	
	// @Validated ejecuta el validador despues de llenar el formulario.
	// BindingResult tiene que ir justo despues del parametro validado.
	@PostMapping(value = REGISTRO_URL)
	public String registracion(@Validated @ModelAttribute(FORM_ATTRIBUTE) RegistracionForm formulario, BindingResult results) {
		
		if(results.hasErrors()) return REGISTRACION_VIEW;

		this.servicio.registrar(formulario.getEmail(), formulario.getPassword(), formulario.getUserName(), formulario.getNombre(), formulario.getApellido());
		
		return redirect("/");
	}
}
