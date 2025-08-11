package Ejercicio6;

import java.util.Scanner;

public class NumeroPerfecto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número: ");
        int num = sc.nextInt();

        if (esPerfecto(num)) {
            System.out.println(num + " es un número perfecto.");
        } else {
            System.out.println(num + " no es un número perfecto.");
        }
        sc.close();
    }

    public static boolean esPerfecto(int num) {
        if (num <= 0) return false;
        int sumaDivisores = 0;
        for (int i = 1; i <= num / 2; i++) {
            if (num % i == 0) sumaDivisores += i;
        }
        return sumaDivisores == num;
    }
}
