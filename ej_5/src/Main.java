import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("dame un numero entre 1 y 5 y te escribire esa cantidad de veces la frase hola mundo: ");
        int cantidad = sc.nextInt();
        for (int i = 0; i < cantidad; i++) {
            System.out.println("hola mundo");
        }
    }
}