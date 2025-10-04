package javapoo;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
import java.util.Scanner;
import java.util.ArrayList;

public class SistemaBancario {
    static ArrayList<Cuenta> cuentas = new ArrayList<>();
    static Scanner entrada = new Scanner(System.in);
    
    public static void main(String[] args) {
        int opcion;
        
        do {
            System.out.println("\n=== SISTEMA BANCARIO ===");
            System.out.println("1. Apertura de Cuentas (Ahorro y Corriente)");
            System.out.println("2. Transferencias");
            System.out.println("3. Cajero Automatico");
            System.out.println("4. Cierre de mes (Estado de Cuenta)");
            System.out.println("5. Salir");
            System.out.print("Opcion: ");
            opcion = entrada.nextInt();
            entrada.nextLine(); 
            
            switch(opcion) {
                case 1:
                    abrirCuenta();
                    break;
                case 2:
                    realizarTransferencia();
                    break;
                case 3:
                    cajeroAutomatico();
                    break;
                case 4:
                    cierreMes();
                    break;
                case 5:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        } while(opcion != 5);
        
        entrada.close();
    }
    
    public static void abrirCuenta() {
        System.out.println("\n--- APERTURA DE CUENTA ---");
        System.out.print("Nombres: ");
        String nombres = entrada.nextLine();
        
        System.out.print("Apellidos: ");
        String apellidos = entrada.nextLine();
        
        System.out.print("Edad: ");
        int edad = entrada.nextInt();
        entrada.nextLine();
        
        String representante = "";
        if(edad < 18) {
            System.out.print("Nombres del representante: ");
            String nombresRep = entrada.nextLine();
            System.out.print("Apellidos del representante: ");
            String apellidosRep = entrada.nextLine();
            representante = nombresRep + " " + apellidosRep;
        }
        
        System.out.println("Tipo de cuenta:");
        System.out.println("1. Ahorro");
        System.out.println("2. Corriente");
        System.out.print("Opcion: ");
        int tipoCuenta = entrada.nextInt();
        
        System.out.print("Monto inicial: ");
        double montoInicial = entrada.nextDouble();
        entrada.nextLine();
        
        if(tipoCuenta == 1) {
            CuentaAhorro cuenta = new CuentaAhorro(nombres, apellidos, edad, 
                                                   representante, montoInicial);
            cuentas.add(cuenta);
            System.out.println("\n¡Cuenta de ahorro creada exitosamente!");
            System.out.println("Numero de cuenta: " + cuenta.getNumeroCuenta());
        } else if(tipoCuenta == 2) {
            if(montoInicial < 200000) {
                System.out.println("Error: El monto minimo para cuenta corriente es $200,000 COP");
                return;
            }
            CuentaCorriente cuenta = new CuentaCorriente(nombres, apellidos, edad, 
                                                         representante, montoInicial);
            cuentas.add(cuenta);
            System.out.println("\n¡Cuenta corriente creada exitosamente!");
            System.out.println("Numero de cuenta: " + cuenta.getNumeroCuenta());
        }
    }
    
    public static void realizarTransferencia() {
        if(cuentas.isEmpty()) {
            System.out.println("No hay cuentas registradas");
            return;
        }
        
        System.out.println("\n--- TRANSFERENCIA ---");
        System.out.print("Numero de cuenta origen: ");
        int origen = entrada.nextInt();
        System.out.print("Numero de cuenta destino: ");
        int destino = entrada.nextInt();
        System.out.print("Monto a transferir: ");
        double monto = entrada.nextDouble();
        
        Cuenta cuentaOrigen = buscarCuenta(origen);
        Cuenta cuentaDestino = buscarCuenta(destino);
        
        if(cuentaOrigen != null && cuentaDestino != null) {
            if(cuentaOrigen.getSaldo() >= monto) {
                cuentaOrigen.retirar(monto);
                cuentaDestino.depositar(monto);
                System.out.println("Transferencia exitosa");
            } else {
                System.out.println("Saldo insuficiente");
            }
        } else {
            System.out.println("Cuenta no encontrada");
        }
    }
    
    public static void cajeroAutomatico() {
        if(cuentas.isEmpty()) {
            System.out.println("No hay cuentas registradas");
            return;
        }
        
        System.out.println("\n--- CAJERO AUTOMATICO ---");
        System.out.print("Numero de cuenta: ");
        int numCuenta = entrada.nextInt();
        System.out.print("Monto a retirar: ");
        double monto = entrada.nextDouble();
        System.out.print("¿Es cajero del banco? (true/false): ");
        boolean cajeroPropio = entrada.nextBoolean();
        
        Cuenta cuenta = buscarCuenta(numCuenta);
        if(cuenta != null) {
            double comision = cajeroPropio ? 0 : 4500;
            if(cuenta.getSaldo() >= (monto + comision)) {
                cuenta.retirar(monto + comision);
                System.out.println("Retiro exitoso");
                if(!cajeroPropio) {
                    System.out.println("Comision cobrada: $" + comision);
                }
            } else {
                System.out.println("Saldo insuficiente");
            }
        } else {
            System.out.println("Cuenta no encontrada");
        }
    }
    
    public static void cierreMes() {
        if(cuentas.isEmpty()) {
            System.out.println("No hay cuentas registradas");
            return;
        }
        
        System.out.println("\n--- CIERRE DE MES ---");
        for(Cuenta cuenta : cuentas) {
            cuenta.cierreMensual();
            cuenta.imprimirEstadoCuenta();
        }
    }
    
    public static Cuenta buscarCuenta(int numeroCuenta) {
        for(Cuenta cuenta : cuentas) {
            if(cuenta.getNumeroCuenta() == numeroCuenta) {
                return cuenta;
            }
        }
        return null;
    }
}

abstract class Cuenta {
    protected static int contadorCuentas = 1000;
    protected int numeroCuenta;
    protected String nombres;
    protected String apellidos;
    protected int edad;
    protected String representante;
    protected double saldo;
    
    public Cuenta(String nombres, String apellidos, int edad, 
                 String representante, double saldoInicial) {
        this.numeroCuenta = contadorCuentas++;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.edad = edad;
        this.representante = representante;
        this.saldo = saldoInicial;
    }
    
    public abstract void cierreMensual();
    public abstract double calcularComisionDeposito(double monto);
    
    public double getSaldo() {
        return saldo;
    }
    
    public void depositar(double monto) {
        double comision = calcularComisionDeposito(monto);
        saldo += (monto - comision);
    }
    
    public void retirar(double monto) {
        saldo -= monto;
    }
    
    public void imprimirEstadoCuenta() {
        System.out.println("\n========================================");
        System.out.println("       ESTADO DE CUENTA");
        System.out.println("========================================");
        System.out.println("Numero de cuenta: " + numeroCuenta);
        System.out.println("Titular: " + nombres + " " + apellidos);
        if(edad < 18) {
            System.out.println("Representante: " + representante);
        }
        System.out.println("Saldo actual: $" + saldo + " COP");
        System.out.println("========================================");
    }
    
    public int getNumeroCuenta() {
        return numeroCuenta;
    }
}

class CuentaAhorro extends Cuenta {
    private static final double TASA_RENDIMIENTO = 0.022;
    
    public CuentaAhorro(String nombres, String apellidos, int edad, 
                       String representante, double saldoInicial) {
        super(nombres, apellidos, edad, representante, saldoInicial);
    }
    
    @Override
    public void cierreMensual() {
        double rendimiento = saldo * (TASA_RENDIMIENTO / 12);
        saldo += rendimiento;
        System.out.println("Rendimiento aplicado: $" + rendimiento);
    }
    
    @Override
    public double calcularComisionDeposito(double monto) {
        if(monto < 500000) {
            return 5000;
        } else if(monto >= 500000 && monto < 2000000) {
            return 3000 + (monto * 0.01);
        } else if(monto >= 2000000 && monto <= 10000000) {
            return 2000 + (monto * 0.005);
        } else if(monto > 10000000 && monto < 100000000) {
            return monto * 0.018;
        } else {
            return monto * 0.02;
        }
    }
}

class CuentaCorriente extends Cuenta {
    private static final double TASA_MANTENIMIENTO = 0.015;
    private static final double COSTO_CHEQUE = 3000;
    
    public CuentaCorriente(String nombres, String apellidos, int edad, 
                          String representante, double saldoInicial) {
        super(nombres, apellidos, edad, representante, saldoInicial);
    }
    
    @Override
    public void cierreMensual() {
        double mantenimiento = saldo * TASA_MANTENIMIENTO;
        saldo -= mantenimiento;
        System.out.println("Mantenimiento cobrado: $" + mantenimiento);
    }
    
    @Override
    public double calcularComisionDeposito(double monto) {
        if(monto < 500000) {
            return 7000;
        } else if(monto >= 500000 && monto < 2000000) {
            return 5000 + (monto * 0.02);
        } else if(monto >= 2000000 && monto <= 10000000) {
            return 4000 + (monto * 0.02);
        } else {
            return monto * 0.033;
        }
    }
    
    public void emitirCheque() {
        saldo -= COSTO_CHEQUE;
    }
}
