package ar.com.hairapp.exceptions;

public class MultipleUsersFoundException extends RuntimeException{
	private static final long serialVersionUID = -2342507151301494341L;
	private static final String ERR_MSG = "Se detectaron mas de un usuario registrado con el mail [%s]";
	
	public MultipleUsersFoundException(String email) {
		super(String.format(email, email));
	}
}
