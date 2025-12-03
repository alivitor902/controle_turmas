package exception;

/**
 * Exceção personalizada quando matrícula não é possível.
 */
public class MatriculaException extends Exception {
    public MatriculaException(String message) {
        super(message);
    }
}
