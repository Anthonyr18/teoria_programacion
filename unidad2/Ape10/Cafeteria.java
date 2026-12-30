import java.util.Scanner;

public class Cafeteria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String repetir = "";
        int tipo = 0;
        float CAFE = 1.50f;
        float SANDWICH = 2.50f;
        float JUGO = 2.00f;

        do {
            System.out.print("Cantidad de clientes a atender: ");
            int clientes = sc.nextInt();
            float totalRecaudado = 0f;
            int totalProductosVendidos = 0;

            for (int i = 1; i <= clientes; i++) {
                sc.nextLine();
                System.out.print("\nNombre del cliente " + i + ": ");
                String nombre = sc.nextLine();

                do {
                    System.out.println("1 = Cafe $1.50");
                    System.out.println("2 = Sandwich $2.50");
                    System.out.println("3 = Jugo natural $2.00");
                    System.out.print("Opcion: ");
                    tipo = sc.nextInt();
                    if (tipo < 1 || tipo > 3) {
                        System.out.println("Producto invalido. Intente de nuevo.");
                    }
                } while (tipo < 1 || tipo > 3);

                System.out.print("Cantidad de productos que va a comprar: ");
                int cantidad = sc.nextInt();

                String nombreProd = "";
                float precio = 0f;

                switch (tipo) {
                    case 1:
                        nombreProd = "Cafe";
                        precio = CAFE;
                        break;
                    case 2:
                        nombreProd = "Sandwich";
                        precio = SANDWICH;
                        break;
                    case 3:
                        nombreProd = "Jugo natural";
                        precio = JUGO;
                        break;
                }

                float subtotal = precio * cantidad;
                totalRecaudado += subtotal;
                totalProductosVendidos += cantidad;

                System.out.println("\n--- Detalles de la compra ---");
                System.out.println("Cliente: " + nombre);
                System.out.printf("Producto: %s ($%.2f) x%d%n", nombreProd, precio, cantidad);
                System.out.printf("Total a pagar: $%.2f%n", subtotal);
            }
            System.out.println("-----------------------------------------------------------");
            System.out.println("-----------------------------------------------------------");
            System.out.println("--- Resumen del dia ---");
            System.out.printf("Total de clientes atendidos: %d%n", clientes);
            System.out.printf("Total de productos vendidos: %d%n", totalProductosVendidos);
            System.out.printf("Total recaudado fue: $%.2f%n", totalRecaudado);

            System.out.println("-----------------------------------------------------------");
            System.out.print("Desea repetir? (S/N): ");
            repetir = sc.next();
        } while (repetir.equalsIgnoreCase("S"));

        System.out.println("\nGracias por su compra. Bendiciones.");

        sc.close();
    }
}