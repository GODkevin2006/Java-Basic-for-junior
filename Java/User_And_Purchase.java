package Java;
import java.util.Scanner;

public class User_And_Purchase {
    public static void main(String[] args) {

        Scanner sc =  new Scanner(System.in);
        double precioFinal = 0;

        System.out.println("Ingrese el tipo de usuario");
        String tipoUsuario = sc.nextLine().toUpperCase();

        System.out.println("ingrese el valor");
        double precio=sc.nextDouble();


        switch (tipoUsuario) {

            case "PREMIUM":
                precioFinal = precio-precio * 0.2;
                System.out.println("Por ser premium tu precio es:" + precioFinal);
                break;
            case "REGULAR":
                if (precio >= 100) {
                    precioFinal = precio-precio * 0.1;
                    System.out.println("Por ser regular y la compra igual o mayor a 100 es: " + precioFinal);
                } else if (precio >= 50 && precio <= 99){
                    precioFinal = precio-precio * 0.05;
                    System.out.println("Por ser regular y la compra es de 50 a 90 es: " + precioFinal);
                } else {
                    precioFinal = precio;
                    System.out.println("No tiene descuento Total es: " + precioFinal);
                }
                break;
            case "NUEVO":
                precioFinal = precio-precio * 0.15;
                System.out.println("Por ser nuevo el Total es: " + precioFinal);
                break;
            default:
                System.out.println("Error de usuario");

        }
    }

}