package ar.com.hairapp.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import ar.com.hairapp.forms.RegistracionForm;

@Controller
public class RegistracionController extends BaseController{
	public static final String REGISTRACION_URL = "/registracion";
	public static final String REGISTRO_URL = "/registro";


	@GetMapping(value = REGISTRACION_URL)
	public String init(Model model) {
		model.addAttribute(FORM_ATTRIBUTE, new RegistracionForm());
		return "registracion";
	}
	
	@PostMapping()
	public String registracion(@ModelAttribute(FORM_ATTRIBUTE) RegistracionForm formulario) {
		formulario.getEmail();
		return redirect("/");
	}
}
