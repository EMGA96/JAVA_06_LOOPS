package SuperRetos;

import java.util.Objects;
import java.util.Scanner;

public class SuperReto5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double saldo = 1, ingreso, retiro, convercion, convercionR;
        String usuario, contra, usuarioCom = "root", contraCom = "rootroot";
        String[] cambios = new String[10];
        int opcion, opcion1, opcion2, opcion3;
        int operaciones = 0;
        double MXNVsUSD = 17.45, USDVsMXN = 0.057, EURVsMXN = 20.37, MXNVsEUR = 0.049, EURVsUSD = 1.17, USDVsEUR = 0.86;

        System.out.println("Bienvenido a su cajero de confianza.\nInicio de sesión\nUsuario:root -- contraseña:rootroot.\nIngrese su usuario:");
        usuario = scanner.nextLine();
        System.out.println("Ingrese su contraseña:");
        contra = scanner.nextLine();

        if (Objects.equals(usuario, usuarioCom) && Objects.equals(contra, contraCom)) {

            do {

                System.out.println("""
                        Bienvenido.
                        ¿Que operación desea realizar ( Max de operaciones = 10) ?
                        1.Consultar saldo
                        2.Ingresar dinero
                        3.Retirar dinero
                        4.Consultar últimos movimientos
                        5.Convertir divisas
                        6.Salir (presione 0).""");

                opcion= scanner.nextInt();

                switch (opcion) {
                    case 1:
                        System.out.println("Su saldo actual es de: "+ saldo);
                        cambios[operaciones] = "Revision de saldo, saldo consultado: "+ saldo;
                        operaciones++;
                        break;
                    case 2:
                        System.out.println("¿Que cantidad deseas depositar?");
                        ingreso = scanner.nextDouble();
                        saldo = saldo + ingreso;
                        System.out.println("Saldo nuevo: " + saldo);
                        cambios[operaciones] = "Deposito, nuevo saldo: "+ saldo;
                        operaciones++;
                        break;
                    case 3:
                        if (saldo <= 0) {
                            System.out.println("No tienes fondos carnal, talvez nos debes (ahí va el poli)");
                        }else {
                            System.out.println("Cuentas con: "+ saldo + "\n¿Que cantidad deseas retirar?");
                            retiro = scanner.nextDouble();
                            if(retiro <= saldo){
                                saldo = saldo - retiro;
                                cambios[operaciones] = "Retiro de saldo:\n Monto de retiro: "+ retiro + "saldo final" + saldo;
                                System.out.println("Tu saldo después de retirar es: " + saldo);
                            }else{
                                System.out.println("No cuentas con ese baro bro.");
                            }
                        }
                        operaciones++;
                        break;
                    case 4:
                        if (operaciones != 0) {
                            System.out.println("Ultimas operaciones:");
                            for (int i = 0; i <= operaciones; i++) {
                                System.out.println("Operación "+(i+1)+": "+ cambios[i]);
                            }
                            cambios[operaciones] = "consulta de operaciones entre operación: 0 y " + operaciones;
                        }else {
                            System.out.println("No se an realizado operaciones.");
                        }
                        operaciones++;
                        break;
                    case 5:
                        System.out.println("""
                                Tipos de conversiones, Seleccione entre 1-3:
                                
                                1.- MXN ↔ USD
                                2. -MXN ↔ EUR
                                3.- USD ↔ EUR\s""");
                        opcion1 = scanner.nextInt();

                        if (opcion1 == 1) {
                            System.out.println("La conversion de moneda MXN a USD es de:");
                            System.out.println(MXNVsUSD + " - Es igual a: " + USDVsMXN);
                            System.out.println("Quieres convertir alguna cantidad\n1.- Si.\n2.- No");
                            opcion2 = scanner.nextInt();
                            if (opcion2 == 1) {
                                System.out.println("Quieres convertir de:\n1.- MXN a USD.\n2.- USD a MXN");
                                opcion3 = scanner.nextInt();
                                if (opcion3 == 1) {
                                    System.out.println("Ingrese la cantidad en MXN: ");
                                    convercion = scanner.nextDouble();
                                    convercionR = convercion * USDVsMXN;
                                    System.out.println(convercion + "MXN son equivalentes a " + convercionR + "USD");
                                } else if (opcion3 == 2) {
                                    System.out.println("Ingrese la cantidad en USD: ");
                                    convercion = scanner.nextDouble();
                                    convercionR = convercion * MXNVsUSD;
                                    System.out.println(convercion + "USD son equivalentes a " + convercionR + "MXN");
                                }
                            } else if (opcion2 == 2) {
                                System.out.println("Saliendo de conversiones :v");
                            }else {
                                System.out.println("No se selecciono una opción. intente nuevamente.");
                            }

                        } else if (opcion1 == 2) {
                            System.out.println("La conversion de moneda MXN a EUR es de:");
                            System.out.println(MXNVsEUR + " - Es igual a: " + EURVsUSD);
                            System.out.println("Quieres convertir alguna cantidad\n1.- Si.\n2.- No");
                            opcion2 = scanner.nextInt();
                            if (opcion2 == 1) {
                                System.out.println("Quieres convertir de:\n1.- MXN a EUR.\n2.- EUR a MXN");
                                opcion3 = scanner.nextInt();
                                if (opcion3 == 1) {
                                    System.out.println("Ingrese la cantidad en MXN: ");
                                    convercion = scanner.nextDouble();
                                    convercionR = convercion * EURVsMXN;
                                    System.out.println(convercion + "MXN son equivalentes a " + convercionR + "EUR");
                                } else if (opcion3 == 2) {
                                    System.out.println("Ingrese la cantidad en EUR: ");
                                    convercion = scanner.nextDouble();
                                    convercionR = convercion * MXNVsEUR;
                                    System.out.println(convercion + "EUR son equivalentes a " + convercionR + "MXN");
                                }
                            } else if (opcion2 == 2) {
                                System.out.println("Saliendo de conversiones :v");
                            }else {
                                System.out.println("No se selecciono una opción. intente nuevamente.");
                            }


                        } else if (opcion1 == 3) {
                            System.out.println("La conversion de moneda USD a EUR es de:");
                            System.out.println(USDVsEUR + " - Es igual a: " + EURVsUSD);
                            System.out.println("Quieres convertir alguna cantidad\n1.- Si.\n2.- No");
                            opcion2 = scanner.nextInt();
                            if (opcion2 == 1) {
                                System.out.println("Quieres convertir de:\n1.- USD a EUR.\n2.- EUR a USD");
                                opcion3 = scanner.nextInt();
                                if (opcion3 == 1) {
                                    System.out.println("Ingrese la cantidad en USD: ");
                                    convercion = scanner.nextDouble();
                                    convercionR = convercion * EURVsUSD;
                                    System.out.println(convercion + "USD son equivalentes a " + convercionR + "EUR");
                                } else if (opcion3 == 2) {
                                    System.out.println("Ingrese la cantidad en EUR: ");
                                    convercion = scanner.nextDouble();
                                    convercionR = convercion * USDVsEUR;
                                    System.out.println(convercion + "EUR son equivalentes a " + convercionR + "USD");
                                }
                            } else if (opcion2 == 2) {
                                System.out.println("Saliendo de conversiones :v");
                            }else {
                                System.out.println("No se selecciono una opción. intente nuevamente.");
                            }

                        }else {
                            System.out.println("No ingresaste una opción correcta.");
                        }
                        operaciones++;
                        break;
                    case 0:
                        System.out.println("Saliendo\nGracias por su visita. :3");
                        break;
                    default:
                        System.out.println("No pusiste un valor valido ( lee las instrucciones)");
                }

            }while (opcion != 0 && operaciones < 10) ;
            if (operaciones == 10){
                System.out.println("Limite de operaciones alcanzado.");
            }

        }else{
            System.out.println("Usuario o contraseña incorrecta. intente de nuevo");
        }
    }
}
