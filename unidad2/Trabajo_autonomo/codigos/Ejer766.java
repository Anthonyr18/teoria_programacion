import java.util.Scanner;

public class Ejer766 {

    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);

        // Declaración e inicialización de todas las variables numéricas en 0
        int opcionMenu = 0, numGrupos = 0, g = 0, r = 0;
        final int registrosPorGrupo = 5;
        float promedioActual = 0.0f, sumaGrupo = 0.0f, sumaGeneral = 0.0f, promedioGrupo = 0.0f, promedioGeneral = 0.0f;
        float maxGrupo = 0.0f, minGrupo = 0.0f, maxGeneral = 0.0f, minGeneral = 0.0f;
        int grupoMejor = 0, grupoPeor = 0, totalValidos = 0, totalRechazados = 0, especialesGeneral = 0;
        int especialesGrupo = 0, catA = 0, catB = 0, catC = 0;
        float porcA = 0.0f, porcB = 0.0f, porcC = 0.0f, porcRechazados = 0.0f;
        boolean datosProcesados = false;

        // Ciclo Hacer-Mientras (do-while) para administrar el menú interactivo
        do {
            System.out.println("==================================================");
            System.out.println("  SISTEMA INTEGRAL DE ADMINISTRACIÓN ACADÉMICA    ");
            System.out.println("==================================================");
            System.out.println("1. Registrar y procesar calificaciones por grupos");
            System.out.println("2. Consultar últimos resultados generados");
            System.out.println("3. Salir del sistema");
            System.out.print("Seleccione una opción (1-3): ");
            opcionMenu = sn.nextInt();

            // Condicional múltiple (switch) para el menú
            switch (opcionMenu) {
                case 1:
                    // Validación de cantidad de grupos con ciclo Mientras (while)
                    System.out.print("Ingrese la cantidad de grupos de estudiantes a procesar (mínimo 1): ");
                    numGrupos = sn.nextInt();
                    while (numGrupos <= 0) {
                        System.out.print("Error: Debe ingresar al menos 1 grupo. Intente nuevamente: ");
                        numGrupos = sn.nextInt();
                    }

                    // Reinicio de acumuladores y contadores generales en 0
                    sumaGeneral = 0.0f;
                    totalValidos = 0;
                    totalRechazados = 0;
                    especialesGeneral = 0;
                    catA = 0;
                    catB = 0;
                    catC = 0;
                    maxGeneral = 0.0f;
                    minGeneral = 0.0f;
                    grupoMejor = 0;
                    grupoPeor = 0;

                    // Ciclos Para (for) anidados: externo para grupos, interno para los 5 registros
                    for (g = 1; g <= numGrupos; g++) {
                        System.out.println("--------------------------------------------------");
                        System.out.println("PROCESANDO GRUPO ACADÉMICO #" + g);
                        System.out.println("--------------------------------------------------");

                        // Reinicio de variables parciales por grupo en 0
                        sumaGrupo = 0.0f;
                        maxGrupo = 0.0f;
                        minGrupo = 0.0f;
                        especialesGrupo = 0;

                        for (r = 1; r <= registrosPorGrupo; r++) {
                            System.out.println("Grupo " + g + " | Estudiante " + r + " de " + registrosPorGrupo);
                            System.out.print("Ingrese el promedio en puntos (0 - 100): ");
                            promedioActual = sn.nextFloat();

                            // Ciclo Mientras (while) para validar entrada y contar rechazos sin perder datos
                            while (promedioActual < 0.0f || promedioActual > 100.0f) {
                                totalRechazados++;
                                System.out.println("ERROR: Calificación fuera de rango (0 - 100 pts). Registro rechazado.");
                                System.out.print("Ingrese nuevamente el promedio para Grupo " + g + ", Estudiante " + r + ": ");
                                promedioActual = sn.nextFloat();
                            }

                            // Acumulación y conteo de registros válidos
                            sumaGrupo += promedioActual;
                            sumaGeneral += promedioActual;
                            totalValidos++;

                            // Detección de valores extremos del grupo partiendo de 0
                            if (r == 1) {
                                maxGrupo = promedioActual;
                                minGrupo = promedioActual;
                            } else {
                                if (promedioActual > maxGrupo) {
                                    maxGrupo = promedioActual;
                                }
                                if (promedioActual < minGrupo) {
                                    minGrupo = promedioActual;
                                }
                            }

                            // Detección de valores extremos generales partiendo de 0
                            if (totalValidos == 1) {
                                maxGeneral = promedioActual;
                                minGeneral = promedioActual;
                            } else {
                                if (promedioActual > maxGeneral) {
                                    maxGeneral = promedioActual;
                                }
                                if (promedioActual < minGeneral) {
                                    minGeneral = promedioActual;
                                }
                            }

                            // Condicionales dobles y múltiples anidadas para clasificación académica
                            if (promedioActual >= 85.0f) {
                                if (g == 1) {
                                    System.out.println("   -> Clasificación: Excelencia A+ (Cuadro de Honor Grupo Principal)");
                                } else {
                                    System.out.println("   -> Clasificación: Sobresaliente A (Alto Rendimiento)");
                                }
                                catA++;

                                if (promedioActual >= 95.0f) {
                                    especialesGrupo++;
                                    especialesGeneral++;
                                    System.out.println("   -> [CONDICIÓN ESPECIAL]: Mención Honorífica por puntaje élite.");
                                }
                            } else {
                                if (promedioActual >= 70.0f && promedioActual < 85.0f) {
                                    if (r == 5) {
                                        System.out.println("   -> Clasificación: Aprobado B+ (Cierre Destacado de Grupo)");
                                    } else {
                                        System.out.println("   -> Clasificación: Aprobado B (Rendimiento Satisfactorio)");
                                    }
                                    catB++;
                                } else {
                                    System.out.println("   -> Clasificación: Reprobado / Supletorio C (Rendimiento Insuficiente)");
                                    catC++;
                                }
                            }
                        }

                        // Cálculos parciales del grupo
                        promedioGrupo = sumaGrupo / registrosPorGrupo;

                        // Comparación entre grupos para determinar el mejor y peor promedio
                        if (g == 1) {
                            grupoMejor = 1;
                            grupoPeor = 1;
                        } else {
                            float promedioAnterior = (sumaGeneral - sumaGrupo) / ((g - 1) * registrosPorGrupo);
                            if (promedioGrupo > promedioAnterior) {
                                grupoMejor = g;
                            }
                            if (promedioGrupo < promedioAnterior) {
                                grupoPeor = g;
                            }
                        }

                        // Informe parcial al finalizar cada grupo
                        System.out.println(">>> INFORME PARCIAL - GRUPO #" + g + " <<<");
                        System.out.printf("Acumulado de puntos del grupo: %.2f pts%n", sumaGrupo);
                        System.out.printf("Promedio general del grupo: %.2f pts%n", promedioGrupo);
                        System.out.printf("Calificación máxima del grupo: %.2f pts%n", maxGrupo);
                        System.out.printf("Calificación mínima del grupo: %.2f pts%n", minGrupo);
                        System.out.println("Estudiantes con mención especial (>=95): " + especialesGrupo);
                        System.out.println();
                    }

                    // Cálculos del Informe General con protección contra división entre cero
                    if (totalValidos > 0) {
                        promedioGeneral = sumaGeneral / totalValidos;
                        porcA = (catA * 100.0f) / totalValidos;
                        porcB = (catB * 100.0f) / totalValidos;
                        porcC = (catC * 100.0f) / totalValidos;
                    } else {
                        promedioGeneral = 0.0f;
                        porcA = 0.0f;
                        porcB = 0.0f;
                        porcC = 0.0f;
                    }

                    if ((totalValidos + totalRechazados) > 0) {
                        porcRechazados = (totalRechazados * 100.0f) / (totalValidos + totalRechazados);
                    } else {
                        porcRechazados = 0.0f;
                    }

                    datosProcesados = true;

                    // Presentación del Informe General
                    System.out.println("==================================================");
                    System.out.println("        INFORME GENERAL DE RENDIMIENTO            ");
                    System.out.println("==================================================");
                    System.out.printf("Acumulado total de puntos: %.2f pts%n", sumaGeneral);
                    System.out.printf("Promedio general institucional: %.2f pts%n", promedioGeneral);
                    System.out.printf("Calificación máxima global: %.2f pts%n", maxGeneral);
                    System.out.printf("Calificación mínima global: %.2f pts%n", minGeneral);
                    System.out.println("--------------------------------------------------");
                    System.out.println("DESGLOSE POR CLASIFICACIÓN ACADÉMICA:");
                    System.out.printf("Categoría A (Sobresaliente >=85): %d (%.2f%%)%n", catA, porcA);
                    System.out.printf("Categoría B (Aprobado 70-84): %d (%.2f%%)%n", catB, porcB);
                    System.out.printf("Categoría C (Insuficiente <70): %d (%.2f%%)%n", catC, porcC);
                    System.out.println("Registros con condición especial (>=95): " + especialesGeneral);
                    System.out.println("--------------------------------------------------");
                    System.out.println("CONTROL DE CALIDAD Y COMPARATIVA DE GRUPOS:");
                    System.out.println("Registros válidos procesados: " + totalValidos);
                    System.out.printf("Intentos rechazados por error: %d (%.2f%%)%n", totalRechazados, porcRechazados);
                    System.out.println("Grupo con rendimiento superior: Grupo #" + grupoMejor);
                    System.out.println("Grupo con rendimiento inferior: Grupo #" + grupoPeor);
                    System.out.println("==================================================");
                    break;

                case 2:
                    // Consulta de resultados previos
                    if (datosProcesados) {
                        System.out.println("==================================================");
                        System.out.println("        CONSULTA DE ÚLTIMOS RESULTADOS           ");
                        System.out.println("==================================================");
                        System.out.printf("Acumulado general: %.2f pts%n", sumaGeneral);
                        System.out.printf("Promedio general: %.2f pts%n", promedioGeneral);
                        System.out.printf("Máxima global: %.2f pts | Mínima global: %.2f pts%n", maxGeneral, minGeneral);
                        System.out.printf("Cat A: %d (%.2f%%) | Cat B: %d (%.2f%%) | Cat C: %d (%.2f%%)%n", 
                                          catA, porcA, catB, porcB, catC, porcC);
                        System.out.println("Registros rechazados: " + totalRechazados);
                        System.out.println("Grupo destacado: #" + grupoMejor + " | Grupo bajo: #" + grupoPeor);
                        System.out.println("==================================================");
                    } else {
                        System.out.println("Aviso: Aún no se han procesado datos. Seleccione la opción 1 primero.");
                    }
                    break;

                case 3:
                    System.out.println("Finalizando el sistema académico de manera controlada. ¡Hasta pronto!");
                    break;

                default:
                    System.out.println("Error: Opción de menú no válida. Por favor ingrese 1, 2 o 3.");
                    break;
            }

        } while (opcionMenu != 3);

        // Cierre del Scanner
        sn.close();
    }
}