import java.util.Scanner;

public class Ejer767 {

    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);

        // Declaración de variables generales
        int opcionMenu, numGrupos, g, r;
        final int registrosPorGrupo = 5;
        float ventaActual, sumaGrupo, sumaGeneral = 0.0f, promedioGrupo, promedioGeneral = 0.0f;
        float maxGrupo, minGrupo, maxGeneral = -1.0f, minGeneral = 999999.0f;
        int grupoMejor = 0, grupoPeor = 0, totalValidos = 0, totalRechazados = 0, especialesGeneral = 0;
        int especialesGrupo, catA = 0, catB = 0, catC = 0;
        float porcA = 0.0f, porcB = 0.0f, porcC = 0.0f, porcRechazados = 0.0f;
        boolean datosProcesados = false;

        // Ciclo Hacer-Mientras (do-while) para administrar el menú interactivo
        do {
            System.out.println("==================================================");
            System.out.println("   SISTEMA INTEGRAL DE ADMINISTRACIÓN DE VENTAS   ");
            System.out.println("==================================================");
            System.out.println("1. Registrar y procesar ventas por grupos");
            System.out.println("2. Consultar últimos resultados generados");
            System.out.println("3. Salir del sistema");
            System.out.print("Seleccione una opción (1-3): ");
            opcionMenu = sn.nextInt();

            // Condicional múltiple (switch) para el menú
            switch (opcionMenu) {
                case 1:
                    // Validación de cantidad de grupos con ciclo Mientras (while)
                    System.out.print("Ingrese la cantidad de grupos de vendedores a procesar (mínimo 1): ");
                    numGrupos = sn.nextInt();
                    while (numGrupos <= 0) {
                        System.out.print("Error: Debe ingresar al menos 1 grupo. Intente nuevamente: ");
                        numGrupos = sn.nextInt();
                    }

                    // Reinicio de acumuladores y contadores generales para nueva ejecución
                    sumaGeneral = 0.0f;
                    totalValidos = 0;
                    totalRechazados = 0;
                    especialesGeneral = 0;
                    catA = 0;
                    catB = 0;
                    catC = 0;
                    maxGeneral = -1.0f;
                    minGeneral = 999999.0f;
                    grupoMejor = 0;
                    grupoPeor = 0;

                    // Ciclos Para (for) anidados: externo para grupos, interno para los 5 registros
                    for (g = 1; g <= numGrupos; g++) {
                        System.out.println("--------------------------------------------------");
                        System.out.println("PROCESANDO GRUPO #" + g);
                        System.out.println("--------------------------------------------------");

                        // Reinicio de variables parciales por grupo
                        sumaGrupo = 0.0f;
                        maxGrupo = -1.0f;
                        minGrupo = 999999.0f;
                        especialesGrupo = 0;

                        for (r = 1; r <= registrosPorGrupo; r++) {
                            System.out.println("Grupo " + g + " | Registro " + r + " de " + registrosPorGrupo);
                            System.out.print("Ingrese el total vendido en USD ($100 - $5000): ");
                            ventaActual = sn.nextFloat();

                            // Ciclo Mientras (while) para validar entrada y contar rechazos sin perder datos
                            while (ventaActual < 100.0f || ventaActual > 5000.0f) {
                                totalRechazados++;
                                System.out.println("ERROR: Valor fuera de rango ($100 - $5000). Registro rechazado.");
                                System.out.print("Ingrese nuevamente el total vendido para Grupo " + g + ", Registro " + r + ": ");
                                ventaActual = sn.nextFloat();
                            }

                            // Acumulación y conteo de registros válidos
                            sumaGrupo += ventaActual;
                            sumaGeneral += ventaActual;
                            totalValidos++;

                            // Condicionales simples para valores extremos del grupo
                            if (ventaActual > maxGrupo) {
                                maxGrupo = ventaActual;
                            }
                            if (ventaActual < minGrupo) {
                                minGrupo = ventaActual;
                            }

                            // Condicionales simples para valores extremos generales
                            if (ventaActual > maxGeneral) {
                                maxGeneral = ventaActual;
                            }
                            if (ventaActual < minGeneral) {
                                minGeneral = ventaActual;
                            }

                            // Condicionales dobles y múltiples anidadas para clasificación
                            if (ventaActual >= 3500.0f) {
                                // Condición anidada por grupo
                                if (g == 1) {
                                    System.out.println("   -> Clasificación: Categoría A+ (Líder Grupo Principal)");
                                } else {
                                    System.out.println("   -> Clasificación: Categoría A (Alto Rendimiento)");
                                }
                                catA++;

                                // Identificación de condición especial (ventas élite >= 4500)
                                if (ventaActual >= 4500.0f) {
                                    especialesGrupo++;
                                    especialesGeneral++;
                                    System.out.println("   -> [CONDICIÓN ESPECIAL]: Bono por venta élite alcanzado.");
                                }
                            } else {
                                if (ventaActual >= 1500.0f && ventaActual < 3500.0f) {
                                    // Condición anidada según número de registro
                                    if (r == 5) {
                                        System.out.println("   -> Clasificación: Categoría B+ (Cierre Sólido de Grupo)");
                                    } else {
                                        System.out.println("   -> Clasificación: Categoría B (Rendimiento Estándar)");
                                    }
                                    catB++;
                                } else {
                                    System.out.println("   -> Clasificación: Categoría C (Rendimiento Básico)");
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
                        System.out.printf("Total vendido del grupo: $%.2f%n", sumaGrupo);
                        System.out.printf("Promedio del grupo: $%.2f%n", promedioGrupo);
                        System.out.printf("Venta máxima del grupo: $%.2f%n", maxGrupo);
                        System.out.printf("Venta mínima del grupo: $%.2f%n", minGrupo);
                        System.out.println("Registros especiales (élite): " + especialesGrupo);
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
                    System.out.println("           INFORME GENERAL DE OPERACIONES         ");
                    System.out.println("==================================================");
                    System.out.printf("Total general vendido: $%.2f%n", sumaGeneral);
                    System.out.printf("Promedio general por registro: $%.2f%n", promedioGeneral);
                    System.out.printf("Venta máxima global: $%.2f%n", maxGeneral);
                    System.out.printf("Venta mínima global: $%.2f%n", minGeneral);
                    System.out.println("--------------------------------------------------");
                    System.out.printf("Categoría A (Alto): %d (%.2f%%)%n", catA, porcA);
                    System.out.printf("Categoría B (Estándar): %d (%.2f%%)%n", catB, porcB);
                    System.out.printf("Categoría C (Básico): %d (%.2f%%)%n", catC, porcC);
                    System.out.println("Registros con condición especial: " + especialesGeneral);
                    System.out.println("--------------------------------------------------");
                    System.out.println("CONTROL DE CALIDAD Y COMPARATIVA:");
                    System.out.println("Registros válidos procesados: " + totalValidos);
                    System.out.printf("Intentos rechazados por error: %d (%.2f%%)%n", totalRechazados, porcRechazados);
                    System.out.println("Grupo con tendencia superior: Grupo #" + grupoMejor);
                    System.out.println("Grupo con tendencia inferior: Grupo #" + grupoPeor);
                    System.out.println("==================================================");
                    break;

                case 2:
                    // Consulta de resultados previos
                    if (datosProcesados) {
                        System.out.println("==================================================");
                        System.out.println("        CONSULTA DE ÚLTIMOS RESULTADOS           ");
                        System.out.println("==================================================");
                        System.out.printf("Total general vendido: $%.2f%n", sumaGeneral);
                        System.out.printf("Promedio general: $%.2f%n", promedioGeneral);
                        System.out.printf("Máximo global: $%.2f | Mínimo global: $%.2f%n", maxGeneral, minGeneral);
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
                    System.out.println("Finalizando el sistema de manera controlada. ¡Hasta pronto!");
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