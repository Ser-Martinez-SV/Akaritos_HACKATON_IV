import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("¿Cuantos casos de prueba deberan ser procesados?");
        int casosDePrueba = sc.nextInt();
        //empezar bucle que acabe cuando casosDePrueba sea = las veces que se haya repetido
        for (int i = 0; i < casosDePrueba; i++) {
            System.out.println("dame un año entre -10000 y 10000 que no sea el 0");
            int añoA = sc.nextInt();
            System.out.println("dame otro año mayor que el anterior entre -10000 y 10000 que no sea el 0");
            int añoB = sc.nextInt();
            System.out.println("dame otro año mayor que el anterior entre -10000 y 10000 que no sea el 0");
            int añoC = sc.nextInt();
            if (añoB - añoA < añoA - añoB) {
                System.out.println("el mas cercano seria: " + añoA);
            } else if (añoB - añoA > añoA - añoB) {
                System.out.println("el mas cercano seria: " + añoC);
            } else {
                System.out.println("EMPATE");
            }
        }
    }
}