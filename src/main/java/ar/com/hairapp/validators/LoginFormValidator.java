package ar.com.hairapp.validators;

import javax.xml.validation.Validator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;

import ar.com.hairapp.domain.Usuario;
import ar.com.hairapp.exceptions.MultipleUsersFoundException;
import ar.com.hairapp.forms.LoginForm;
import ar.com.hairapp.services.UsuarioService;

@Component
public class LoginFormValidator implements org.springframework.validation.Validator{
	
	@Autowired
	private UsuarioService servicio;

	@Override
	public boolean supports(Class<?> clazz) {
		return LoginForm.class.equals(clazz);
	}

	@Override
	public void validate(Object target, Errors errors) {
		LoginForm form = (LoginForm) target;
		
		if(form.getEmail() == null || form.getEmail().isBlank()) {
			errors.rejectValue("email", "email.empty");
		} else {
			try {
				Usuario user = this.servicio.obtener(form.getEmail());
				if(user==null) errors.rejectValue("email", "email.not.exists");
			}catch(MultipleUsersFoundException ex){
				errors.rejectValue("email", "email.multiple.found");
			}
		}
	}
	
}
