package ar.com.hairapp.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RegistracionController {
	public static final String REGISTRACION_URL = "/registro";

	@GetMapping(value = REGISTRACION_URL)
	public String init() {
		return "registracion";
	}
}
