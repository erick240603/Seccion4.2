package mx.edu.itses.oracleproblema;
import java.util.Scanner;
public class OracleProblema {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el número de personas que van al viaje: ");
        int personas = sc.nextInt();

        int capacidadBus = 45;

        int buses = personas / capacidadBus;
        int PersonasEnFurgonetas = personas % capacidadBus;

        System.out.println("Número de autobuses necesarios: " + buses);
        System.out.println("Personas que irán en furgonetas: " + PersonasEnFurgonetas);
    }
}
