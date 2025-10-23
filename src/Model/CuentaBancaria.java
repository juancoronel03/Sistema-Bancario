package Model;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Clase abstracta que representa una cuenta bancaria generica.
 * Contiene la logica comun y el metodo para registrar los movimientos
 * en el archivo CSV dentro de src/Persistence.
 * 
 * @author Felipe Coronel
 * @version 1.0
 */
public abstract class CuentaBancaria {
    /** Nombre del titular de la cuenta */
    protected String titular;

    /** Numero unico de la cuenta */
    protected String numeroCuenta;

    /** Saldo actual de la cuenta */
    protected double saldo;

    /** Formato de fecha y hora para registrar movimientos */
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    /** Ruta del archivo CSV dentro de src/Persistence */
    private static final Path RUTA_CSV = Paths.get("src", "Persistence", "movimientos.csv");

    // Bloque estatico para crear la carpeta y el archivo CSV si no existen
    static {
        try {
            if (Files.notExists(RUTA_CSV.getParent())) {
                Files.createDirectories(RUTA_CSV.getParent());
            }
            if (Files.notExists(RUTA_CSV)) {
                try (BufferedWriter w = Files.newBufferedWriter(RUTA_CSV, StandardOpenOption.CREATE)) {
                    w.write("fechaHora;numeroCuenta;titular;tipoMovimiento;monto;saldo;descripcion");
                    w.newLine();
                }
            }
        } catch (IOException e) {
            System.err.println("No se pudo inicializar el archivo CSV de movimientos: " + e.getMessage());
        }
    }

    /**
     * Constructor de la clase CuentaBancaria.
     * 
     * @param titular Nombre del titular
     * @param numeroCuenta Numero unico de la cuenta
     * @param saldoInicial Saldo inicial de la cuenta
     */
    public CuentaBancaria(String titular, String numeroCuenta, double saldoInicial) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }

    /**
     * Deposita una cantidad en la cuenta.
     * 
     * @param monto Monto a depositar
     * @throws OperacionInvalidaException Si el monto es menor o igual a cero
     */
    public void depositar(double monto) throws OperacionInvalidaException {
        if (monto <= 0) {
            throw new OperacionInvalidaException("El monto a depositar debe ser mayor que 0.");
        }
        saldo += monto;
        escribirMovimientoCSV("DEPOSITO", monto, saldo, "Deposito en cuenta");
    }

    /**
     * Retira una cantidad de la cuenta si el saldo es suficiente.
     * 
     * @param monto Monto a retirar
     * @throws OperacionInvalidaException Si el monto no es valido
     * @throws SaldoInsuficienteException Si el saldo no alcanza para realizar el retiro
     */
    public void retirar(double monto) throws OperacionInvalidaException, SaldoInsuficienteException {
        if (monto <= 0) {
            throw new OperacionInvalidaException("El monto a retirar debe ser mayor que 0.");
        }
        if (monto > saldo) {
            SaldoInsuficienteException sie = new SaldoInsuficienteException("Saldo insuficiente: " + saldo);
            throw new OperacionInvalidaException("No se puede completar el retiro.", sie);
        }
        saldo -= monto;
        escribirMovimientoCSV("RETIRO", monto, saldo, "Retiro en cuenta");
    }

    /**
     * Metodo abstracto que calcula los intereses segun el tipo de cuenta.
     * 
     * @return Monto de intereses calculados
     */
    public abstract double calcularIntereses();

    public String getTitular() { return titular; }
    public String getNumeroCuenta() { return numeroCuenta; }
    public double getSaldo() { return saldo; }

    @Override
    public String toString() {
        return "CuentaBancaria [titular=" + titular + ", numeroCuenta=" + numeroCuenta + ", saldo=" + saldo + "]";
    }
    /**
     * Registra un movimiento en el archivo CSV con formato:
     * fechaHora;numeroCuenta;titular;tipoMovimiento;monto;saldo;descripcion
     * 
     * @param tipoMovimiento Tipo de operacion (deposito, retiro)
     * @param monto Monto de la operacion
     * @param saldoResultante Saldo final tras la operacion
     * @param descripcion Texto descriptivo del movimiento
     */
   protected void escribirMovimientoCSV(String tipoMovimiento, double monto, double saldoResultante, String descripcion) {
    String descripcionSafe = descripcion == null ? "" : descripcion.replace(";", " ");
    String titularSafe = titular == null ? "" : titular.replace(";", " ");
    String linea = String.format("%s;%s;%s;%s;%.2f;%.2f;%s",
            LocalDateTime.now().format(FMT),
            numeroCuenta,
            titularSafe,
            tipoMovimiento,
            monto,
            saldoResultante,
            descripcionSafe);

    try (BufferedWriter w = Files.newBufferedWriter(RUTA_CSV, StandardOpenOption.APPEND)) {
        w.write(linea);
        w.newLine();
    } catch (IOException e) {
        System.err.println("Error al escribir en movimientos.csv: " + e.getMessage());
    }
}
}



    

