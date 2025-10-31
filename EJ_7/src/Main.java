import java.util.Scanner;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa el Número al que vamos a hacer una Suma de Digitos :) (Si es Negativo se Cerrrara)");
        int numero = sc.nextInt();

        String texto;

        int suma;
        while (numero > 0) {
            texto = numero + "";
            suma = 0;

            for (int i = 0; i < texto.length(); i++) {
                if (texto.length() - 1 == i ) {
                    System.out.print(texto.charAt(i) + " = ");
                }else {
                    System.out.print(texto.charAt(i) + " + ");
                }
                suma += (texto.charAt(i) - 48);
                //String n = Character.toString(texto.charAt(i))
                //suma += Integer.parseInt(n);
            }

            System.out.println(suma);
            System.out.println("Añade otro numero (Si es Negativo se Cerrrara)");
            numero = sc.nextInt();
        }
    }
}