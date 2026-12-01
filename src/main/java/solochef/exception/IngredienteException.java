
package solochef.exception;

@SuppressWarnings("serial")
public class IngredienteException extends Exception {

    public IngredienteException() {
        super();
    }

    public IngredienteException(String message) {
        super(message);
    }

    public IngredienteException(Throwable cause) {
        super(cause);
    }

    public IngredienteException(String message, Throwable cause) {
        super(message, cause);
    }
}
