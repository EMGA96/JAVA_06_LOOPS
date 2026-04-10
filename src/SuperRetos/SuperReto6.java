package SuperRetos;

import java.util.Scanner;

public class SuperReto6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;

        System.out.println("Bienvenido\nEste programa te da la secuencia de Fibonacci\ncuantas iteraciones quieres para mostrar su secuencia.");

        n = scanner.nextInt();
        int[] valor;
        valor = new int[n];

        int num1 = 0, num2 = 1, nuevo;

        if (n == 0) {
            System.out.println("0");
        } else if (n == 1) {
            System.out.println("0,1");

        } else {

            for (int i = 0; i < n; i++) {
                valor[i]= num1;

                nuevo = num1 + num2;
                num1 = num2;
                num2 = nuevo;

            }
            System.out.println("La secuencia hasta "+n+" es:");
            for (int i = 0; i < n; i++) {
                System.out.print(valor[i]+", ");
            }

        }

    }
}
