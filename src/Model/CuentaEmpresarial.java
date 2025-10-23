package Model;

/**
 * Representa una cuenta empresarial con un limite maximo de retiro.
 */
public class CuentaEmpresarial extends CuentaBancaria {

    /** Limite maximo permitido por cada retiro */
    private double limiteRetiro;

    /**
     * Constructor de la clase CuentaEmpresarial.
     * 
     * @param titular Nombre del titular
     * @param numeroCuenta Numero de cuenta
     * @param saldoInicial Saldo inicial
     * @param limiteRetiro Limite maximo por retiro
     */
    public CuentaEmpresarial(String titular, String numeroCuenta, double saldoInicial, double limiteRetiro) {
        super(titular, numeroCuenta, saldoInicial);
        this.limiteRetiro = limiteRetiro;
    }

    /**
     * Retira un monto validando que no supere el limite permitido.
     */
    @Override
    public void retirar(double monto) throws OperacionInvalidaException, SaldoInsuficienteException {
        if (monto > limiteRetiro) {
            throw new OperacionInvalidaException("Monto excede el limite de retiro por operacion.");
        }
        super.retirar(monto);
        escribirMovimientoCSV("RETIRO", monto, saldo, "Retiro empresarial dentro del limite permitido");
    }

    /**
     * Calcula los intereses de la cuenta empresarial.
     * 
     * @return Intereses generados
     */
    @Override
    public double calcularIntereses() {
        return saldo * 01; // 1% mensual
    }
}



