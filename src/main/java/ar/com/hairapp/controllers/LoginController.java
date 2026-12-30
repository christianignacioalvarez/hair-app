package ar.com.hairapp.controllers;

import org.hibernate.engine.jdbc.mutation.spi.BindingGroup;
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
import org.springframework.web.bind.WebDataBinder;
import ar.com.hairapp.exceptions.MultipleUsersFoundException;
import ar.com.hairapp.forms.RegistracionForm;
import ar.com.hairapp.services.UsuarioService;
import ar.com.hairapp.validators.LoginFormValidator;

@Controller
public class LoginController extends BaseController{
	
	public static final String INICIAR_SESION_URL = "/iniciarsesion";
	public static final String LOGIN_URL = "/login";
	
	@Autowired
	private UsuarioService servicio;
	
	@Autowired
	private LoginFormValidator validador;
	
	//conexion entre el DATAbinder y el validador
	
	@InitBinder(value = FORM_ATTRIBUTE)//Con esta anottation, cada que vez que reciba un formulario tiene que utilizar este validador 
	void initFormValidator(WebDataBinder binder) {
		binder.addValidators(this.validador);
	}


	@GetMapping(value = INICIAR_SESION_URL)
	public String init(Model model) {
		return "iniciarsesion";
	}
	
	@PostMapping(value = LOGIN_URL)
	public String login(@Validated @ModelAttribute(FORM_ATTRIBUTE) RegistracionForm formulario, BindingResult results) {
		//Si hay errores se redirige a la vista iniciarsesion
		if(results.hasErrors()) return "iniciarsesion";
		//Si no hay errores, se redirige al home porque el susuario se logueo sin problema.
		return redirect("/");
	}

}
