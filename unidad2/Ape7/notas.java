import java.util.Scanner;

public class notas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Declaración de variables para los datos de entrada
        double notaIndividual, notaGrupal, notaFinalEval;

        System.out.println("=== SISTEMA DE CALCULO DE NOTA - UNIDAD 1 ===");

        // Solicitud y validación de la Evaluación Individual (30%)
        System.out.print("Ingrese la nota de la Evaluacion Individual (0 - 10): ");
        notaIndividual = scanner.nextDouble();
        if (notaIndividual < 0 || notaIndividual > 10) {
            System.out.println("Error: La calificacion debe estar entre 0 y 10.");
            scanner.close();
            return; // Termina el programa si el rango es inválido
        }

        // Solicitud y validación del Trabajo Grupal (30%)
        System.out.print("Ingrese la nota del Trabajo Grupal (0 - 10): ");
        notaGrupal = scanner.nextDouble();
        if (notaGrupal < 0 || notaGrupal > 10) {
            System.out.println("Error: La calificacion debe estar entre 0 y 10.");
            scanner.close();
            return;
        }

        //Solicitud y validación de la Evaluación Final (40%)
        System.out.print("Ingrese la nota de la Evaluacion Final (0 - 10): ");
        notaFinalEval = scanner.nextDouble();
        if (notaFinalEval < 0 || notaFinalEval > 10) {
            System.out.println("Error: La calificacion debe estar entre 0 y 10.");
            scanner.close();
            return;
        }

        //Proceso: Cálculo del promedio ponderado
        double promedioPonderado = (notaIndividual * 0.30) + (notaGrupal * 0.30) + (notaFinalEval * 0.40);

        // 6. Proceso: Determinación del nivel de desempeño
        String nivelDesempeno = "";
        if (promedioPonderado >= 9.00 && promedioPonderado <= 10.00) {
            nivelDesempeno = "Excelente";
        } else if (promedioPonderado >= 8.00 && promedioPonderado <= 8.99) {
            nivelDesempeno = "Muy bueno";
        } else if (promedioPonderado >= 7.00 && promedioPonderado <= 7.99) {
            nivelDesempeno = "Bueno";
        } else if (promedioPonderado >= 5.00 && promedioPonderado <= 6.99) {
            nivelDesempeno = "Regular";
        } else {
            nivelDesempeno = "Deficiente";
        }

        // Proceso: Determinación del estado (Aprobado / Reprobado)
        String estadoFinal = (promedioPonderado >= 7.00) ? "Aprobado" : "Reprobado";

        // 8. Mensajes condicionales adicionales colocados MÁS ARRIBA
        System.out.println("\n----------------------------------------");
        if (promedioPonderado < 7.00) {
            System.out.println("- Mensaje:                     El estudiante requiere refuerzo académico.");
        } else if (promedioPonderado >= 9.00) {
            System.out.println("- Mensaje:                     ¡Felicitaciones! Rendimiento sobresaliente.");
        }

        // Salida de resultado
        
        System.out.println("----------------------------------------");
        System.out.println("- Evaluacion Individual (30%): " + notaIndividual);
        System.out.println("- Trabajo Grupal (30%):        " + notaGrupal);
        System.out.println("- Evaluacion Final (40%):      " + notaFinalEval);
        System.out.println("----------------------------------------");
        System.out.printf("- Promedio Ponderado:          %.2f\n", promedioPonderado);
        System.out.println("- Nivel de Desempeno:          " + nivelDesempeno);
        System.out.println("- Estado Final:                " + estadoFinal);
       

        scanner.close();
    }
}