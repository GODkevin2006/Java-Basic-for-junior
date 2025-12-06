package Java;
import java.util.Scanner;

public class Loops {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um numero de vueltas: ");
        Integer nVueltas = sc.nextInt();
        System.out.println("ingrese el numero que quiere encontrar");
        Integer nEncontrar = sc.nextInt();
        Integer iterador = 0;

        if(nVueltas<=nEncontrar) {
            System.out.println("el numero de vueltas debe ser mayor al numeron que quiere encontrar");
            return;
        }

            while(iterador<=nVueltas){
                if(iterador.equals(nEncontrar)){
                    System.out.println("se encontro");
                }
                iterador++;


            }
        }


    }
