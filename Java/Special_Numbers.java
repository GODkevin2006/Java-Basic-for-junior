package Java;
import java.util.Scanner;

public class Special_Numbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese un numero: ");
        int num = sc.nextInt();
        sc.close();

        boolean esEspecial =
                ((num % 2 == 0) && (num > 50)) ||
                        ((num % 5 == 0) && (num < 20)) ||
                        (num == 99);

        System.out.println("El numero ingresado es: (" + num + ") es: ");
        if (esEspecial) {
            System.out.println("Especial.");
        } else {
            System.out.println("No especial.");
        }

    }
}