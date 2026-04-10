package SuperRetos;

import java.util.Random;
import java.util.Scanner;

public class SuperReto1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int ganador;
        int participantes;

        System.out.println("Bienvenido a la ruleta ganadora:\nIngresa la cantidad de participantes y yo voy a elegir al ganador.\nNumero de participantes:");
        participantes = scanner.nextInt();
        ganador = random.nextInt(participantes);

        System.out.println("El ganador es el participante número: " + ganador);

    }
}
