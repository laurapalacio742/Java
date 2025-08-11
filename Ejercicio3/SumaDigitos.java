package Ejercicio3;

import java.util.Scanner;

public class SumaDigitos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número entero: ");
        int num = sc.nextInt();

        System.out.println("Suma de sus dígitos: " + sumaDigitos(num));
        sc.close();
    }

    public static int sumaDigitos(int num) {
        num = Math.abs(num);
        int suma = 0;
        while (num > 0) {
            suma += num % 10;
            num /= 10;
        }
        return suma;
    }
}
