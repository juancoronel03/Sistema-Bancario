package Model;

/**
 * Excepcion que indica que el saldo disponible no es suficiente
 * para completar una operacion.
 */
public class SaldoInsuficienteException extends Exception {

    /**
     * Constructor de la excepcion.
     * @param mensaje Descripcion del error
     */
    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}

