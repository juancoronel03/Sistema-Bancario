package Model;

/**
 * Representa una cuenta de ahorros con una tasa de interes mensual.
 */
public class CuentaAhorros extends CuentaBancaria {

    /** Tasa de interes mensual */
    private double tasaMensual;

    /**
     * Constructor de la clase CuentaAhorros.
     * 
     * @param titular Nombre del titular
     * @param numeroCuenta Numero unico de la cuenta
     * @param saldoInicial Saldo inicial
     * @param tasaMensual Tasa de interes mensual
     */
    public CuentaAhorros(String titular, String numeroCuenta, double saldoInicial, double tasaMensual) {
        super(titular, numeroCuenta, saldoInicial);
        this.tasaMensual = tasaMensual;
    }

    /**
     * Calcula los intereses mensuales.
     * 
     * @return Intereses generados
     */
    @Override
    public double calcularIntereses() {
        return saldo * tasaMensual;
    }

    /**
     * Registra el deposito especificando el tipo de cuenta.
     */
    @Override
    public void depositar(double monto) throws OperacionInvalidaException {
        super.depositar(monto);
        escribirMovimientoCSV("DEPOSITO", monto, saldo, "Deposito en cuenta de ahorros");
    }
}


