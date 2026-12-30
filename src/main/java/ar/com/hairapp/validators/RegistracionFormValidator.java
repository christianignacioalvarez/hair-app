package ar.com.hairapp.validators;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import ar.com.hairapp.domain.Usuario;
import ar.com.hairapp.forms.RegistracionForm;
import ar.com.hairapp.helpers.ValidationUtils;
import ar.com.hairapp.services.UsuarioService;

@Component
public class RegistracionFormValidator implements Validator {

	public static final int PASSWORD_MIN_LENGTH = 8;

	@Autowired
	private UsuarioService servicio;

	@Override
	public boolean supports(Class<?> clazz) {
		return RegistracionForm.class.equals(clazz);
	}

	@Override
	public void validate(Object target, Errors errors) {
		RegistracionForm form = (RegistracionForm) target;

		this.validarEmail(form, errors);
		this.validarPassword(form, errors);
		this.validarUserName(form, errors);
		this.validarNombre(form, errors);
		this.validarApellido(form, errors);
	}

	// Obligatorio, con formato valido, longitud maxima y que no exista otro usuario con ese email
	private void validarEmail(RegistracionForm form, Errors errors) {
		String email = form.getEmail();

		if (ValidationUtils.isEmpty(email)) {
			errors.rejectValue("email", "email.empty");
		} else if (ValidationUtils.tieneMasDe(email, Usuario.EMAIL_MAX_LENGHT)) {
			errors.rejectValue("email", "email.max.lenght", new Integer[] { Usuario.EMAIL_MAX_LENGHT }, null);
		} else if (!ValidationUtils.isValidEmail(email)) {
			errors.rejectValue("email", "email.invalid");
		} else if (this.servicio.existeUsuario(email)) {
			errors.rejectValue("email", "email.already.exists");
		}
	}

	// Obligatoria, con largo minimo y maximo
	private void validarPassword(RegistracionForm form, Errors errors) {
		String password = form.getPassword();

		if (ValidationUtils.isEmpty(password)) {
			errors.rejectValue("password", "password.empty");
		} else if (ValidationUtils.tieneMenosDe(password, PASSWORD_MIN_LENGTH)) {
			errors.rejectValue("password", "password.too.short", new Object[] { PASSWORD_MIN_LENGTH }, null);
		} else if (ValidationUtils.tieneMasDe(password, Usuario.PASSWORD_MAX_LENGHT)) {
			errors.rejectValue("password", "password.too.long", new Object[] { Usuario.PASSWORD_MAX_LENGHT }, null);
		}
	}

	// Obligatorio, con longitud maxima
	private void validarUserName(RegistracionForm form, Errors errors) {
		String userName = form.getUserName();

		if (ValidationUtils.isEmpty(userName)) {
			errors.rejectValue("userName", "userName.empty");
		} else if (ValidationUtils.tieneMasDe(userName, Usuario.USERNAME_MAX_LENGHT)) {
			errors.rejectValue("userName", "userName.too.long", new Object[] { Usuario.USERNAME_MAX_LENGHT }, null);
		}
	}

	// Opcional: solo se controla la longitud maxima
	private void validarNombre(RegistracionForm form, Errors errors) {
		if (ValidationUtils.tieneMasDe(form.getNombre(), Usuario.NAME_MAX_LENGHT)) {
			errors.rejectValue("nombre", "nombre.too.long", new Object[] { Usuario.NAME_MAX_LENGHT }, null);
		}
	}

	// Opcional: solo se controla la longitud maxima
	private void validarApellido(RegistracionForm form, Errors errors) {
		if (ValidationUtils.tieneMasDe(form.getApellido(), Usuario.LASTNAME_MAX_LENGHT)) {
			errors.rejectValue("apellido", "apellido.too.long", new Object[] { Usuario.LASTNAME_MAX_LENGHT }, null);
		}
	}
}