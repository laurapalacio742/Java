package Ejercicio7;

import java.util.Scanner;

public class SerieFibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese cuántos términos de Fibonacci quiere: ");
        int N = sc.nextInt();

        fibonacci(N);
        sc.close();
    }

    public static void fibonacci(int n) {
        int a = 0, b = 1;
        System.out.print("Serie Fibonacci: ");
        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            int siguiente = a + b;
            a = b;
            b = siguiente;
        }
        System.out.println();
    }
}
