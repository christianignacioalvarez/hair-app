package ar.com.hairapp.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController extends BaseController{
	public static final String HOME_URL="/home";
	
	@GetMapping(value = HOME_URL)
	public String home() {
		return "home";
	}

}
