package edu.bbte.idde.krim2255.spring.dataaccess.exceptions;

public class NotFoundException extends Exception {

    public NotFoundException() {
        super("Component not found");
    }

    public NotFoundException(String message) {
        super(message);
    }

    public NotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

}
