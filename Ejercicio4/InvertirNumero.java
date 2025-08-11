package Ejercicio4;

import java.util.Scanner;

public class InvertirNumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número: ");
        int num = sc.nextInt();

        System.out.println("Número invertido: " + invertirNumero(num));
        sc.close();
    }

    public static int invertirNumero(int num) {
        int invertido = 0;
        while (num != 0) {
            invertido = invertido * 10 + num % 10;
            num /= 10;
        }
        return invertido;
    }
}
