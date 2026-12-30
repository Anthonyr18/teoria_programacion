import java.util.Scanner;

public class Ejer3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. DECLARACIÓN DE VARIABLES
        int cantPacientes, prioridad;
        int validos, rechazados, totalProcesados;
        int sumaParcial, sumaGeneral;
        float mayor, menor, promedioParcial, promedioGeneral;
        String continuar, clasificacionRegistro, clasificacionFinal;

        // 2. CICLO HACER-MIENTRAS (do-while)
        do {
            // Reinicio de contadores y acumuladores generales
            validos = 0;
            rechazados = 0;
            sumaGeneral = 0;
            mayor = 0.0f;
            menor = 0.0f;

            System.out.println("=================================================");
            System.out.println("   SISTEMA DE GESTIÓN DE REGISTROS MÉDICOS       ");
            System.out.println("=================================================");
            System.out.print("Ingrese la cantidad de pacientes a procesar: ");
            cantPacientes = sc.nextInt();

            // Validación básica de pacientes
            while (cantPacientes < 1) {
                System.out.print("Error: Debe ingresar al menos 1 paciente. Intente nuevamente: ");
                cantPacientes = sc.nextInt();
            }

            // 3. CICLO PARA PRINCIPAL (Por cada paciente)
            for (int i = 1; i <= cantPacientes; i++) {
                sumaParcial = 0;
                System.out.println("\n--- PACIENTE #" + i + " ---");

                // 4. CICLO PARA ANIDADO (Grupo de 12 registros por paciente)
                for (int j = 1; j <= 12; j++) {
                    System.out.print("Ingrese puntaje de prioridad del registro " + j + " (1 a 100): ");
                    prioridad = sc.nextInt();

                    // 5. CICLO MIENTRAS DE VALIDACIÓN (Rango 1 a 100)
                    while (prioridad < 1 || prioridad > 100) {
                        System.out.println("ERROR: El valor " + prioridad + " es inválido. Debe estar entre 1 y 100.");
                        rechazados++;
                        System.out.print("Ingrese nuevamente el puntaje del registro " + j + ": ");
                        prioridad = sc.nextInt();
                    }

                    // 6. CLASIFICACIÓN DEL REGISTRO (Condicionales)

                    // A) Condición Simple (Alerta de puntaje máximo)
                    if (prioridad == 100) {
                        System.out.println("   [!] ALERTA CRÍTICA: Puntaje máximo registrado (100 pts).");
                    }

                    // B) Condición Doble (Tipo de atención)
                    if (prioridad >= 50) {
                        System.out.println("   -> Estado: Atención Prioritaria.");
                    } else {
                        System.out.println("   -> Estado: Atención Estándar / En espera.");
                    }

                    // C) Condición Múltiple + D) Decisión Anidada
                    if (prioridad >= 1 && prioridad <= 30) {
                        clasificacionRegistro = "Prioridad Baja (Nivel 1)";
                    } else if (prioridad >= 31 && prioridad <= 70) {
                        clasificacionRegistro = "Prioridad Media (Nivel 2)";
                    } else {
                        // Rango 71 a 100: Prioridad Alta con Decisión Anidada
                        if (prioridad >= 71 && prioridad <= 85) {
                            clasificacionRegistro = "Prioridad Alta - Urgencia Moderada (Nivel 3A)";
                        } else {
                            clasificacionRegistro = "Prioridad Alta - Emergencia Vital (Nivel 3B)";
                        }
                    }

                    System.out.println("   -> Clasificación asignada: " + clasificacionRegistro);

                    // 7. ACTUALIZACIÓN DE CONTADORES, ACUMULADORES Y EXTREMOS
                    validos++;
                    sumaParcial += prioridad;
                    sumaGeneral += prioridad;

                    // Inicialización en el primer registro válido para que menor no quede en 0.0
                    if (validos == 1) {
                        mayor = prioridad;
                        menor = prioridad;
                    } else {
                        if (prioridad > mayor) {
                            mayor = prioridad;
                        }
                        if (prioridad < menor) {
                            menor = prioridad;
                        }
                    }
                }

                // 8. RESULTADO PARCIAL POR PACIENTE
                promedioParcial = (float) sumaParcial / 12;
                System.out.printf(">> Resumen Paciente #%d -> Suma parcial: %d | Promedio parcial: %.2f%n", 
                                  i, sumaParcial, promedioParcial);
            }

            // 9. CÁLCULOS GENERALES E INFORME FINAL
            totalProcesados = validos + rechazados;
            promedioGeneral = (float) sumaGeneral / validos;

            // Clasificación final basada en el promedio general
            if (promedioGeneral <= 30) {
                clasificacionFinal = "Lote de Riesgo Bajo";
            } else if (promedioGeneral <= 70) {
                clasificacionFinal = "Lote de Riesgo Moderado";
            } else {
                clasificacionFinal = "Lote de Riesgo Crítico / Alto";
            }

            System.out.println("\n=================================================");
            System.out.println("            INFORME FINAL DE RESULTADOS          ");
            System.out.println("=================================================");
            System.out.println("Total de registros procesados : " + totalProcesados);
            System.out.println("Cantidad de registros válidos : " + validos);
            System.out.println("Cantidad de registros rechazados: " + rechazados);
            System.out.printf("Promedio general de prioridad : %.2f%n", promedioGeneral);
            System.out.println("Mayor valor registrado        : " + mayor);
            System.out.println("Menor valor registrado        : " + menor);
            System.out.println("Clasificación final del lote  : " + clasificacionFinal);
            System.out.println("=================================================");

            // 10. CONTROL DE REPETICIÓN DEL SISTEMA
            System.out.print("\n¿Desea procesar otro grupo de pacientes? (S/N): ");
            continuar = sc.next();

        } while (continuar.equalsIgnoreCase("S"));

        System.out.println("Sistema finalizado.");
        sc.close();
    }
}