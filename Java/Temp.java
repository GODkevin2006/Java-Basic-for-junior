package Java;
import java.util.Scanner;

public class Temp {
    public static void main(String[] args) {

        Scanner temperatura = new Scanner(System.in);
        System.out.println("Ingrese la temperatura: ");
        double temp = temperatura.nextDouble();

        if (temp < 0) {
            System.out.println("Congelante. ");
        } else if (temp <= 15) {
            System.out.println("Frío. ");
        } else if (temp <= 25) {
            System.out.println("Templado. ");
        } else {
            System.out.println("Caliente. ");
        }
    }
}