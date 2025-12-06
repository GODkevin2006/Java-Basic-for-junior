package Java;
import java.util.Scanner;

public class Positive_Negative_Multiple_Numbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int sumPositive = 0;
        int negativeCounter = 0;

        System.out.println("Ingresa numeros: ");

        for (int i = 0; i < 100; i++) {

            int numer = sc.nextInt();

            if (numer == 0) {
                break;
            }if (numer > 0) {
                sumPositive = sumPositive + numer;
                System.out.println("Suma de positivos: " + sumPositive);
            }if (numer < 0) {
                negativeCounter++;
            }if (numer % 2 == 0) {
                System.out.println("Número par: " + numer);
            }if (numer % 5 == 0) {
                System.out.println("Este número es múltiplo de 5.");
            }
        }
        System.out.println("Total: ");
        System.out.println("Suma de positivos: " + sumPositive);
        System.out.println("Cantidad de negativos: " + negativeCounter);

        sc.close();
    }
}
