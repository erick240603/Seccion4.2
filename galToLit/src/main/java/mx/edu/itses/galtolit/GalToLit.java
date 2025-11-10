package mx.edu.itses.galtolit;
import java.util.Scanner;
public class GalToLit {

    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);

System.out.println("Ingresa los galones que deseas convertir a litros: ");
double gallons = in.nextDouble();

double liters = gallons * 3.785;

System.out.println(gallons+" gallons equals "+liters+" liters"); 


    }
}
