package Model;

/**
 * Excepcion para operaciones invalidas en cuentas bancarias.
 */
public class OperacionInvalidaException extends Exception {

    /**
     * Constructor simple.
     * @param mensaje Descripcion del error
     */
    public OperacionInvalidaException(String mensaje) {
        super(mensaje);
    }

    /**
     * Constructor con causa encadenada.
     * @param mensaje Descripcion del error
     * @param causa Excepcion original
     */
    public OperacionInvalidaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}


