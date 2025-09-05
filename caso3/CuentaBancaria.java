// caso3/CuentaBancaria.java
import java.util.Scanner;

public class CuentaBancaria {
    private double saldo;
    private String titular;
    
    public CuentaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }
    
    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Depósito exitoso. Nuevo saldo: $" + saldo);
        } else {
            System.out.println("Monto inválido");
        }
    }
    
    public void retirar(double monto) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
            System.out.println("Retiro exitoso. Nuevo saldo: $" + saldo);
        } else {
            System.out.println("Fondos insuficientes o monto inválido");
        }
    }
    
    public void mostrarSaldo() {
        System.out.println("Titular: " + titular);
        System.out.println("Saldo actual: $" + saldo);
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Nombre del titular: ");
        String titular = scanner.nextLine();
        
        System.out.print("Saldo inicial: ");
        double saldoInicial = scanner.nextDouble();
        
        CuentaBancaria cuenta = new CuentaBancaria(titular, saldoInicial);
        
        int opcion;
        do {
            System.out.println("\n1. Depositar");
            System.out.println("2. Retirar");
            System.out.println("3. Ver saldo");
            System.out.println("4. Salir");
            System.out.print("Opción: ");
            opcion = scanner.nextInt();
            
            switch (opcion) {
                case 1:
                    System.out.print("Monto a depositar: ");
                    double deposito = scanner.nextDouble();
                    cuenta.depositar(deposito);
                    break;
                case 2:
                    System.out.print("Monto a retirar: ");
                    double retiro = scanner.nextDouble();
                    cuenta.retirar(retiro);
                    break;
                case 3:
                    cuenta.mostrarSaldo();
                    break;
                case 4:
                    System.out.println("Gracias por usar nuestro servicio");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        } while (opcion != 4);
        
        scanner.close();
    }
}