package ar.com.hairapp.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AppController extends BaseController{
	
	@GetMapping("/")
	public String home() {
		return redirect(HomeController.HOME_URL);
	}

}
