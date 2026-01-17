package club;

import java.util.Scanner;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        int op;
        Club c = new Club();

        do{
            System.out.println("1. Afiliar un socio al club.");
            System.out.println("2. Registrar una persona autorizada por un socio.");
            System.out.println("3. Pagar una factura.");
            System.out.println("4. Registrar un consumo en la cuenta de un socio");
            System.out.println("5. Aumentar fondos de la cuenta de un socio");
            System.out.println("6. Salir");
            System.out.print("Ingrese una opcion: ");
            op = Integer.parseInt(sc.next());
            switch (op){
                case 1: {
                    System.out.print("Ingrese la cédula del socio: ");
                    String cedula = sc.next();
                    System.out.print("Ingrese el nombre del socio: ");
                    String nombre = sc.next();
                    System.out.print("Ingrese el tipo de suscripción (VIP/REGULAR): ");
                    String tipo = sc.next().toUpperCase();

                    try {
                        c.afiliarSocio(cedula, nombre, Socio.Tipo.valueOf(tipo));
                        System.out.println("Socio afiliado exitosamente.");
                    } catch (IllegalArgumentException e) {
                        if (e.getMessage().contains("No enum constant")) {
                            System.out.println("Error: Tipo de suscripción inválido. Debe ser 'VIP' o 'REGULAR'.");
                        } else {
                            System.out.println("Error: " + e.getMessage());
                        }
                    }
                } break;

                case 2: {
                    System.out.print("Ingrese la cédula del socio: ");
                    String cedula = sc.next();
                    System.out.print("Ingrese el nombre de la persona autorizada: ");
                    String autorizado = sc.next();

                    try {
                        c.agregarAutorizadoSocio(cedula, autorizado);
                        System.out.println("Persona autorizada registrada exitosamente.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;

                case 3: {
                    System.out.print("Ingrese la cédula del socio: ");
                    String cedula = sc.next();
                    System.out.print("Ingrese el índice de la factura a pagar: ");
                    int indice = sc.nextInt();

                    try {
                        c.pagarFacturaSocio(cedula, indice);
                        System.out.println("Factura pagada exitosamente.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;

                case 4: {
                    System.out.print("Ingrese la cédula del socio: ");
                    String cedula = sc.next();
                    System.out.print("Ingrese el nombre del cliente: ");
                    String cliente = sc.next();
                    System.out.print("Ingrese el concepto del consumo: ");
                    String concepto = sc.next();
                    System.out.print("Ingrese el valor del consumo: ");
                    double valor = sc.nextDouble();

                    try {
                        c.registrarConsumo(cedula, cliente, concepto, valor);
                        System.out.println("Consumo registrado exitosamente.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;

                case 5: {
                    System.out.print("Ingrese la cédula del socio: ");
                    String cedula = sc.next();
                    System.out.print("Ingrese el monto a aumentar: ");
                    double monto = sc.nextDouble();

                    try {
                        c.aumentarFondosSocio(cedula, monto);
                        System.out.println("Fondos aumentados exitosamente.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;

                case 6:{
                    System.out.println("Gracias!");
                }break;
                default:
                    System.out.println("opcion invalida");
            }

        }while(op!=6);


    }
}