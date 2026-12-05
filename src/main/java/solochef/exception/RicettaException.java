package solochef.exception;

public class RicettaException extends Exception{

    public RicettaException() {
        super();
    }

    public RicettaException(String message, Throwable cause) {
        super(message, cause);
    }

    public RicettaException(Throwable cause) {
        super(cause);
    }

    public RicettaException(String s) {
    }
}
