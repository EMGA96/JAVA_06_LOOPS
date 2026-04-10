package SuperLoops;

import java.util.Scanner;

public class SuperLoops {
    public static void main(String[] args) {
        for (int i = 0; i < 20; i++) {
            System.out.println("hola");
        }

        // Programa que muestre los caracteres String
        String name = "Erick";

        for (int i = 0; i < name.length(); i++) {
            char carecter = name
                    .toLowerCase()
                    .charAt(i);
            System.out.println("caracter en ["+i+"] = "+carecter);
        }

        for (char caracter :name.toCharArray()){
            System.out.println(caracter);
        }

        // tablas de multiplicar
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingresa el número de la tabla que deseas (1-10)");
        int num = scanner.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + num*i);
        }
    }
}
