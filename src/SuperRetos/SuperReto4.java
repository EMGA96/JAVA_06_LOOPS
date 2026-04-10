package SuperRetos;

import java.util.Scanner;

public class SuperReto4 {

//    private static class Usuario {
//        private final String name; // Atributo
//        private final int age;
//        private final double money;
//
//        public Usuario(String nombre, int edad, double ingresos) {
//            this.name=nombre;
//            this.age=edad;
//            this.money=ingresos;
//        }
//    }
    private record Usuario(String name, int age, double money) {
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int banderaso = 0;
        int contador = 0;
        String nombre;
        int edad;
        int opcion;
        double ingresos;
        double prima;

        Usuario[] personas = new Usuario[100];


        System.out.println("Bienvenida Sofía.\nIngresa el primer usuario(Max: 100):");
        System.out.println("Ingresa el nombre del usuario:");
        nombre = scanner.nextLine();
        System.out.println("Ingresa la edad del usuario:");
        edad =  scanner.nextInt();
        System.out.println("¿Cuales son los ingresos de las personas?:");
        ingresos =  scanner.nextDouble();
        personas[contador] = new Usuario(nombre,edad,ingresos);


        do {

            System.out.println("¿Desea agregar otro usuario?\n1.- Agregar otro usuario.\n2.- Calcular primas.");
            opcion = scanner.nextInt();

            switch(opcion){
                case 1:
                    System.out.println("Ingresa el nombre del usuario:");
                    nombre = scanner.next();
                    System.out.println("Ingresa la edad del usuario:");
                    edad =  scanner.nextInt();
                    System.out.println("¿Cuales son los ingresos de las personas?:");
                    ingresos =  scanner.nextDouble();
                    contador = contador + 1;
                    personas[contador] = new Usuario(nombre,edad,ingresos);

                    break;
                case 2:
                    System.out.println("Comenzando calculo...");
                    banderaso = 1;
                    break;
            }

        }while (banderaso == 0 && contador<100);

        for (int i = 0; i <= contador; i++) {
            if (personas[i].age >= 70) {
                if(personas[i].money >= 300){
                    prima = 500 + 500*.1;
                    System.out.println(personas[i].name + " tienes una prima de 500 + 10%, con total de: "+ prima);
                } else {
                    prima = 500 + 500*.05;
                    System.out.println(personas[i].name + " tienes una prima de 500 + 5%, con total de: "+ prima);
                }
            } else if (personas[i].age >= 50 && personas[i].age < 70) {
                if(personas[i].money >= 300){
                    prima = 400 + 400*.1;
                    System.out.println(personas[i].name + " tienes una prima de 400 + 10%, con total de: "+ prima);
                } else {
                    prima = 400 + 400*.05;
                    System.out.println(personas[i].name + " tienes una prima de 400 + 5%, con total de: "+ prima);
                }
            } else if (personas[i].age >= 30 && personas[i].age < 50) {
                if(personas[i].money >= 300){
                    prima = 250 + 250*.1;
                    System.out.println(personas[i].name + " tienes una prima de 250 + 10%, con total de: "+ prima);
                } else {
                    prima = 250 + 250*.05;
                    System.out.println(personas[i].name + " tienes una prima de 250 + 5%, con total de: "+ prima);
                }
            } else if (personas[i].age < 30) {
                if(personas[i].money >= 300){
                    prima = 100 + 100*.1;
                    System.out.println(personas[i].name + " tienes una prima de 100 + 10%, con total de: "+ prima);
                } else {
                    prima = 100 + 100*.05;
                    System.out.println(personas[i].name + " tienes una prima de 100 + 5%, con total de: "+ prima);
                }
            }
        }
    }
}
