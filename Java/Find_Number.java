package Java;
import java.util.Scanner;

public class Find_Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Integer numeroSistema = 7;
        Integer numeroUsuario;
        boolean bandera = false;

        while (!bandera) {
            System.out.println("Ingrese el numero del 1 al 10: ");
            numeroUsuario = sc.nextInt();
            if (numeroUsuario >= 1 && numeroUsuario <= 10) {
                if (numeroUsuario == numeroSistema) {
                    System.out.println("lo encontro");
                    bandera = true;
                } else {
                    System.out.println("no es, intentelo de nuevo");
                }
            }


        }
    }
}