package SuperRetos;

import java.util.Random;
import java.util.Scanner;

public class SuperReto3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int numeroGanador = random.nextInt(1,10);
        int numeroSeleccionado;
        int banderaso = 0;
        System.out.println("Bienvenido a: ADIVINA ADIVINADOR\nEn este juego tienes que adivinar un número entre el 1 y el 10\n¿Listo?\nDime un número:");
        do{
            numeroSeleccionado = scanner.nextInt();
            if (numeroGanador == numeroSeleccionado) {
                System.out.println("Acertaste maestro telepata\nGracias por jugar");
                banderaso = 1;
            } else if (numeroGanador < numeroSeleccionado) {
                System.out.println("UY! te pasaste mano\nTrata de nuevo:");
            } else if (numeroGanador > numeroSeleccionado) {
                System.out.println("UY! te falto carnal\nTrata de nuevo:");
            }
        }while(banderaso == 0);
    }
}
