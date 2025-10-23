package Model;

/**
 * Representa una cuenta corriente con una comision por retiro.
 */
public class CuentaCorriente extends CuentaBancaria {

    /** Comision aplicada a cada retiro */
    private double comision;

    /**
     * Constructor de la clase CuentaCorriente.
     * 
     * @param titular Nombre del titular
     * @param numeroCuenta Numero unico de la cuenta
     * @param saldoInicial Saldo inicial
     * @param comision Comision por cada retiro
     */
    public CuentaCorriente(String titular, String numeroCuenta, double saldoInicial, double comision) {
        super(titular, numeroCuenta, saldoInicial);
        this.comision = comision;
    }

    /**
     * Retira un monto aplicando la comision correspondiente.
     */
    @Override
    public void retirar(double monto) throws OperacionInvalidaException, SaldoInsuficienteException {
        if (monto <= 0) throw new OperacionInvalidaException("Monto invalido.");
        double total = monto + comision;
        if (total > saldo) throw new SaldoInsuficienteException("Saldo insuficiente.");
        saldo -= total;
        escribirMovimientoCSV("RETIRO", monto, saldo, "Retiro con comision de " + comision);
    }

    /**
     * Calcula los intereses de la cuenta corriente.
     * 
     * @return Intereses generados
     */
    @Override
    public double calcularIntereses() {
        return saldo * 05; // 0.5%
    }
}

