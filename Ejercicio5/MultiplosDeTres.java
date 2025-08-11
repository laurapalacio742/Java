package Ejercicio5;

import java.util.Scanner;

public class MultiplosDeTres {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el valor de N: ");
        int N = sc.nextInt();

        System.out.println("Múltiplos de 3 entre 1 y " + N + ":");
        for (int i = 1; i <= N; i++) {
            if (i % 3 == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
        sc.close();
    }
}
