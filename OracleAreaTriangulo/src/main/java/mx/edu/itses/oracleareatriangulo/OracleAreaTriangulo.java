package mx.edu.itses.oracleareatriangulo;
import java.util.Scanner;
public class OracleAreaTriangulo {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingresa la base del triangulo: ");
        double base = sc.nextDouble();
        
        System.out.println("Ingresa la altura del triangulo: ");
        double altura = sc.nextDouble();
        
        double area = 0.5*base*altura;
        
        System.out.println("El área del triangulo es: " + area);
    }
}
