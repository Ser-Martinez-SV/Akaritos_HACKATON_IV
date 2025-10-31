import java.util.Scanner;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("A cuantas personas no conoces");
        int veces = sc.nextInt();
        for (int i = 0; i < veces; i++) {
            System.out.print("Soy " );
            String personas = sc.next();
            System.out.println("Hola  " + personas );
        }
    }
}