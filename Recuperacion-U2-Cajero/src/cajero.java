import java.util.Scanner;

public class cajero {
    public static void main(String[] args) throws Exception {
        Scanner drill = new Scanner(System.in);
        double saldo = 1000.0;
        int intentos = 0;
        int procesos = 0;
        int NipCorrecto = 1234;
        boolean Acceso = false;

        while (intentos < 3 && !Acceso) {
            System.out.println("ingresa tu NIP");
            int NIP = drill.nextInt();

            if (NIP == NipCorrecto) {
                Acceso = true;
                System.out.println("ingresando");
            } else {
                intentos++;
                System.out.println("NIP incorrecto");
                System.out.println("intentos " + intentos + " de 3");
            }
        }

        if (!Acceso) {
            System.out.println("cuenta bloqueada");
            drill.close();
            return;
        }

        int jarvischecasaldo;
        do {
            System.out.println("--CAJERO-- pio pio");
            System.out.println("1.-consultar saldo");
            System.out.println("2.-depositar");
            System.out.println("3.-retirar");
            System.out.println("4.-salir");
            jarvischecasaldo = drill.nextInt();

            if (jarvischecasaldo == 1) {
                System.out.println("tu saldo es: " + saldo);
            } else if (jarvischecasaldo == 2) {
                System.out.println("¿cuanto quieres depositar?");
                double saldoIngresado = drill.nextDouble();
                saldo = saldo + saldoIngresado;
                procesos++;
                System.out.println("saldo: " + saldo);
            } else if (jarvischecasaldo == 3) {
                System.out.println("¿cuanto quieres retirar?");
                double saldoIngresado = drill.nextDouble();

                if (saldoIngresado > saldo) {
                    System.out.println("Fondos insuficientes");
                } else {
                    if (saldoIngresado > 500) {
                        saldo = saldo - saldoIngresado - 10;
                        System.out.println("Se aplico una comision de $10 por retiro mayor a $500.");
                    } else {
                        saldo = saldo - saldoIngresado;
                    }
                    procesos++;
                    System.out.println("saldo es: " + saldo);
                }
            } else if (jarvischecasaldo == 4) {
                System.out.println("Saliendo...");
            } else {
                System.out.println("Opcion no valida");
            }
        } while (jarvischecasaldo != 4);

        System.out.println("Saldo final: " + saldo);
        System.out.println("Operaciones realizadas: " + procesos);
        drill.close();
    }
}