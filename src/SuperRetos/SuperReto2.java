package SuperRetos;

import java.util.Scanner;

public class SuperReto2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bienvenido al programa para saber si un texto es un palíndromo.\nIngresa un texto: ");
        String texto = scanner.nextLine();

        String textoSinE = texto.replaceAll(" ", "");

        int limiteSup = textoSinE.length() -1;
        int banderaso = 0;

        for (int i = 0; i < textoSinE.length(); i++) {
            if (textoSinE.charAt(i) != textoSinE.charAt(limiteSup) ){
                banderaso = 1;
            }
            limiteSup--;
        }
        if (banderaso == 1) {
            System.out.println("No es un real carnal");
        }else {
            System.out.println("Si es :0 OMG");
        }

    }
}
