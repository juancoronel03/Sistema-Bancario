package View;

import Model.*;
import java.util.*;

/**
 * Clase que gestiona la interfaz por consola del sistema bancario.
 * Permite crear cuentas, seleccionar una existente y realizar operaciones.
 */
public class MenuBanco {

    private static List<CuentaBancaria> cuentas = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    /**
     * Metodo principal que muestra el menu principal del banco.
     */
    public static void iniciar() {
        int opcion;
        do {
            System.out.println("\n=== BANCO FELIPE CORONEL ===");
            System.out.println("1. Crear nueva cuenta");
            System.out.println("2. Seleccionar cuenta existente");
            System.out.println("3. Mostrar todas las cuentas");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = leerEntero();

            switch (opcion) {
                case 1 -> menuCrearCuenta();
                case 2 -> menuSeleccionarCuenta();
                case 3 -> mostrarCuentas();
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opcion invalida.");
            }
        } while (opcion != 0);
    }

    /**
     * Submenu para crear una nueva cuenta segun su tipo.
     */
    private static void menuCrearCuenta() {
        int tipo;
        do {
            System.out.println("\n--- CREAR CUENTA ---");
            System.out.println("1. Cuenta corriente");
            System.out.println("2. Cuenta de ahorros");
            System.out.println("3. Cuenta empresarial");
            System.out.println("0. Volver");
            System.out.print("Opcion: ");
            tipo = leerEntero();

            switch (tipo) {
                case 1 -> crearCuentaCorriente();
                case 2 -> crearCuentaAhorros();
                case 3 -> crearCuentaEmpresarial();
                case 0 -> System.out.println("Volviendo al menu principal...");
                default -> System.out.println("Opcion invalida.");
            }
        } while (tipo != 0);
    }

    private static void crearCuentaCorriente() {
        System.out.print("Titular: ");
        String t = sc.nextLine();
        System.out.print("Numero cuenta: ");
        String n = sc.nextLine();
        System.out.print("Saldo inicial: ");
        double s = leerDouble();
        System.out.print("Comision por retiro: ");
        double c = leerDouble();

        cuentas.add(new CuentaCorriente(t, n, s, c));
        System.out.println("Cuenta corriente creada.");
    }

    private static void crearCuentaAhorros() {
        System.out.print("Titular: ");
        String t = sc.nextLine();
        System.out.print("Numero cuenta: ");
        String n = sc.nextLine();
        System.out.print("Saldo inicial: ");
        double s = leerDouble();
        System.out.print("Tasa mensual (ej. 0.01): ");
        double tasa = leerDouble();

        cuentas.add(new CuentaAhorros(t, n, s, tasa));
        System.out.println("Cuenta de ahorros creada.");
    }

    private static void crearCuentaEmpresarial() {
        System.out.print("Titular: ");
        String t = sc.nextLine();
        System.out.print("Numero cuenta: ");
        String n = sc.nextLine();
        System.out.print("Saldo inicial: ");
        double s = leerDouble();
        System.out.print("Limite de retiro por operacion: ");
        double limite = leerDouble();

        cuentas.add(new CuentaEmpresarial(t, n, s, limite));
        System.out.println("Cuenta empresarial creada.");
    }

    private static void menuSeleccionarCuenta() {
        System.out.print("\nIngrese el numero de cuenta: ");
        String numero = sc.nextLine();
        CuentaBancaria cuenta = buscarCuenta(numero);
        if (cuenta == null) {
            System.out.println("No existe una cuenta con ese numero.");
            return;
        }

        int opcion;
        do {
            System.out.println("\n--- OPERACIONES CON " + cuenta.getNumeroCuenta() + " ---");
            System.out.println("1. Depositar");
            System.out.println("2. Retirar");
            System.out.println("3. Consultar saldo");
            System.out.println("4. Calcular intereses");
            System.out.println("0. Volver");
            System.out.print("Opcion: ");
            opcion = leerEntero();

            switch (opcion) {
                case 1 -> depositar(cuenta);
                case 2 -> retirar(cuenta);
                case 3 -> System.out.println("Saldo actual: " + cuenta.getSaldo());
                case 4 -> System.out.println("Intereses calculados: " + cuenta.calcularIntereses());
                case 0 -> System.out.println("Volviendo al menu principal...");
                default -> System.out.println("Opcion invalida.");
            }
        } while (opcion != 0);
    }

    private static CuentaBancaria buscarCuenta(String numero) {
        for (CuentaBancaria c : cuentas)
            if (c.getNumeroCuenta().equals(numero))
                return c;
        return null;
    }

    private static void depositar(CuentaBancaria c) {
        System.out.print("Monto a depositar: ");
        double m = leerDouble();
        try {
            c.depositar(m);
            System.out.println("Deposito realizado. Nuevo saldo: " + c.getSaldo());
        } catch (OperacionInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void retirar(CuentaBancaria c) {
        System.out.print("Monto a retirar: ");
        double m = leerDouble();
        try {
            c.retirar(m);
            System.out.println("Retiro realizado. Nuevo saldo: " + c.getSaldo());
        } catch (OperacionInvalidaException | SaldoInsuficienteException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void mostrarCuentas() {
        if (cuentas.isEmpty()) {
            System.out.println("No hay cuentas registradas.");
        } else {
            cuentas.forEach(System.out::println);
        }
    }

    // ===================================================
    // MÉTODOS SEGUROS DE LECTURA
    // ===================================================

    /** Lee un número entero de forma segura (sin romper el programa). */
    private static int leerEntero() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Ingrese un numero entero valido: ");
            }
        }
    }

    /** Lee un número decimal de forma segura (con punto decimal). */
    private static double leerDouble() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.print("Ingrese un numero decimal valido (use punto .): ");
            }
        }
    }
}





