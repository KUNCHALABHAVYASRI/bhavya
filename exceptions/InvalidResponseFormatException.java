package exceptions;

public class InvalidResponseFormatException extends Exception {
    
	private static final long serialVersionUID = 1L;

	public InvalidResponseFormatException(String msg) { super(msg); }
}
