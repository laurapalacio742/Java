import java.util.Scanner;

public class ContarDigitos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número: ");
        int num = sc.nextInt();

        System.out.println("Cantidad de dígitos: " + contarDigitos(num));
        sc.close();
    }

    public static int contarDigitos(int num) {
        return String.valueOf(Math.abs(num)).length();
    }
}

