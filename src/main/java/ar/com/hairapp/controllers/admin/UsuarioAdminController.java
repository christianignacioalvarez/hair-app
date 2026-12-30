package ar.com.hairapp.controllers.admin;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import ar.com.hairapp.controllers.BaseController;
import ar.com.hairapp.domain.Usuario;
import ar.com.hairapp.services.UsuarioService;

@Controller
public class UsuarioAdminController extends BaseController{
	// URL que atiende este controlador (la misma que va en el link del navbar)
	public static final String LIST_USERS_URL= "/admin/user/list"; 
	
	// Archivo de la vista: src/main/resources/html/admin/users/list.html
	protected static final String LIST_USERS_VIEW = "admin/users/list";
	
	@Autowired
	private UsuarioService servicio;
	
	@GetMapping(value = LIST_USERS_URL)
	public String init(Model modelo) {
		// 1. Se pide la lista al servicio (que la obtiene del repositorio)
		List<Usuario> usuarios = this.servicio.listAll();

		// 2. Se guarda en el modelo con el nombre "listado" (LIST_ATTRIBUTE)
		modelo.addAttribute(LIST_ATTRIBUTE, usuarios);

		// 3. Se devuelve el nombre de la vista, que la recorre con th:each
		return LIST_USERS_VIEW;
	}
}
