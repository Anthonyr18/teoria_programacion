import java.util.Scanner;

public class Ejer1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String repetirOp;

        // Ciclo Hacer-Mientras (do-while)
        do {
            int validos = 0, rechazados = 0;
            float sumaGen = 0, mayorVal = -1, menorVal = 101;

            System.out.print("Cantidad de estudiantes a procesar: ");
            int cantEst = sc.nextInt();

            // Ciclo Para principal
            for (int i = 1; i <= cantEst; i++) {
                float sumaParcial = 0;
                System.out.println("--- Estudiante #" + i + " ---");

                // Ciclo Para anidado (5 registros)
                for (int j = 1; j <= 5; j++) {
                    System.out.print("Ingrese promedio #" + j + " (0-100): ");
                    float nota = sc.nextFloat();

                    // Ciclo Mientras (validación)
                    while (nota < 0 || nota > 100) {
                        rechazados++;
                        System.out.print("Invalido. Ingrese nuevamente (0-100): ");
                        nota = sc.nextFloat();
                    }

                    validos++;
                    sumaParcial += nota;
                    sumaGen += nota;

                    if (nota > mayorVal) mayorVal = nota;
                    if (nota < menorVal) menorVal = nota;

                    // Condicional Simple
                    if (nota == 100) {
                        System.out.println("  * Mencion Honorifica (100)");
                    }

                    // Condicional Doble y Anidada
                    if (nota >= 70) {
                        if (nota >= 90) System.out.println("  * Estado: Aprobado con Distincion");
                        else System.out.println("  * Estado: Aprobado Regular");
                    } else {
                        if (nota >= 50) System.out.println("  * Estado: Reprobado (Supletorio)");
                        else System.out.println("  * Estado: Reprobado Directo");
                    }

                    // Condicional Múltiple
                    switch ((int) (nota / 10)) {
                        case 10: case 9: System.out.println("  * Categoria: A"); break;
                        case 8:          System.out.println("  * Categoria: B"); break;
                        case 7:          System.out.println("  * Categoria: C"); break;
                        case 6: case 5:  System.out.println("  * Categoria: D"); break;
                        default:         System.out.println("  * Categoria: F"); break;
                    }
                }
                System.out.printf(">> Promedio parcial Estudiante #%d: %.2f%n", i, (sumaParcial / 5));
            }

            // Informe Final
            System.out.println("=== INFORME FINAL ===");
            System.out.println("Total procesados : " + (validos + rechazados));
            System.out.println("Validos          : " + validos);
            System.out.println("Rechazados       : " + rechazados);

            if (validos > 0) {
                System.out.printf("Promedio general : %.2f%n", (sumaGen / validos));
                System.out.println("Mayor valor      : " + mayorVal);
                System.out.println("Menor valor      : " + menorVal);
                System.out.println("Clasificacion    : " + ((sumaGen / validos) >= 70 ? "APROBADO" : "DEFICIENTE"));
            }

            System.out.print("¿Procesar otro grupo? (S/N): ");
            repetirOp = sc.next();
        } while (repetirOp.equalsIgnoreCase("S"));

        sc.close();
    }
}