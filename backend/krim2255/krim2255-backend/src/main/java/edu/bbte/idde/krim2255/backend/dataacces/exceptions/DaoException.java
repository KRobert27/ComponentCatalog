package edu.bbte.idde.krim2255.backend.dataacces.exceptions;

public class DaoException extends Exception {

    public DaoException() {
        super("Jdbc Dao Exception");
    }

    public DaoException(String message) {
        super(message);
    }

    public DaoException(String message, Throwable cause) {
        super(message, cause);
    }
}
