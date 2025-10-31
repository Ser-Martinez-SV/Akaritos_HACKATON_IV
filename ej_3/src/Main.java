import java.util.Scanner;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        String resultado = "";
        while (num != 0){
            do {
                if (num >= 1_000_000) {
                    resultado += "H";
                    num -= 1_000_000;
                } else if (num >= 100_000) {
                    resultado += "R";
                    num -= 100_000;
                } else if (num >= 10_000) {
                    resultado += "D";
                    num -= 10_000;
                } else if (num >= 1_000) {
                    resultado += "F";
                    num -= 1_000;
                } else if (num >= 100) {
                    resultado += "C";
                    num -= 100;
                } else if (num >= 10) {
                    resultado += "G";
                    num -= 10;
                } else if (num >= 1) {
                    resultado += "T";
                    num -= 1;
                }
            }while(num>0);
            System.out.println(resultado);
            resultado = "";
            num= sc.nextInt();
        }


    }
}