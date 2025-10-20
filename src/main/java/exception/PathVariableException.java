package exception;

public class PathVariableException extends RuntimeException {

    public PathVariableException(String message) {
        super(message);
    }

    public PathVariableException(Throwable cause) {
        super(cause);
    }
}
