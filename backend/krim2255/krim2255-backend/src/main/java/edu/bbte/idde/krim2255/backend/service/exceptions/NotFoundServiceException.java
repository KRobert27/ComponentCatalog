package edu.bbte.idde.krim2255.backend.service.exceptions;

public class NotFoundServiceException extends Exception {
    public NotFoundServiceException() {
        super();
    }

    public NotFoundServiceException(String message) {
        super(message);
    }

    public NotFoundServiceException(String message, Throwable cause) {
        super(message, cause);
    }

    public NotFoundServiceException(Throwable cause) {
        super(cause);
    }
}
