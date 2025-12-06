package Java;
import java.util.Scanner;

public class Age_For_Activities {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese su edad: ");
        int edad = sc.nextInt();

            if (edad < 12) {
                System.out.println("Mi perro perdon pero no puede participar. ");
            } else if (edad >= 12 && edad <= 17) {
                System.out.println("Puede participar en actividades para jovenes. ");
            } else if (edad >= 18 && edad <= 64) {
                System.out.println("Puede participar en actividades para adultos. ");
            } else {
                System.out.println("Puede participar en actividades para adultos mayores. ");
            }
        }

    }
