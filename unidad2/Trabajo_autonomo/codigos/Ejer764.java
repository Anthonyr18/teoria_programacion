import java.util.Scanner;

public class Ejer764 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int opcionMenu = 0, numGrupos = 0, registrosValidos = 0, registrosRechazados = 0;
        int grupoMax = 0, grupoMin = 0, contEspGrupo = 0, contEspGlobal = 0;
        int contCatA = 0, contCatB = 0, contCatC = 0, contCatD = 0;

        float nivelAlcanzado = 0.0f;
        float sumaGrupo = 0.0f, promedioGrupo = 0.0f, maxGrupo = 0.0f, minGrupo = 0.0f;
        float sumaGlobal = 0.0f, promedioGlobal = 0.0f, maxGlobal = 0.0f, minGlobal = 0.0f;
        float porcCatA = 0.0f, porcCatB = 0.0f, porcCatC = 0.0f, porcCatD = 0.0f;
        float sumaPeriodoAnterior = 0.0f, diferenciaPeriodos = 0.0f, porcentajeVariacion = 0.0f;

        boolean datosProcesados = false;
        boolean entradaValida = false;

        do {
            System.out.println("=======================================================");
            System.out.println("   SISTEMA INTEGRAL DE ADMINISTRACIÓN DE EVALUACIONES");
            System.out.println("=======================================================");
            System.out.println("1. Procesar nuevos grupos (períodos) de evaluaciones");
            System.out.println("2. Consultar último informe general");
            System.out.println("3. Salir del sistema");
            System.out.println("-------------------------------------------------------");
            System.out.print("Seleccione una opción (1-3): ");

            if (scanner.hasNextInt()) {
                opcionMenu = scanner.nextInt();
            } else {
                scanner.next();
                opcionMenu = -1;
            }

            switch (opcionMenu) {
                case 1:
                    sumaGlobal = 0.0f;
                    registrosValidos = 0;
                    registrosRechazados = 0;
                    maxGlobal = -1.0f;
                    minGlobal = 101.0f;
                    grupoMax = 0;
                    grupoMin = 0;
                    contEspGlobal = 0;
                    contCatA = 0;
                    contCatB = 0;
                    contCatC = 0;
                    contCatD = 0;
                    sumaPeriodoAnterior = 0.0f;

                    numGrupos = 0;
                    while (numGrupos <= 0) {
                        System.out.print("Ingrese la cantidad de grupos (períodos) a procesar (mínimo 1): ");
                        if (scanner.hasNextInt()) {
                            numGrupos = scanner.nextInt();
                            if (numGrupos <= 0) {
                                System.out.println("[ERROR] Debe ingresar al menos 1 grupo.");
                            }
                        } else {
                            scanner.next();
                            System.out.println("[ERROR] Entrada inválida. Ingrese un número entero positivo.");
                        }
                    }

                    for (int g = 1; g <= numGrupos; g++) {
                        System.out.println("\n>>> PROCESANDO GRUPO / PERÍODO #" + g + " (5 registros) <<<");

                        sumaGrupo = 0.0f;
                        maxGrupo = -1.0f;
                        minGrupo = 101.0f;
                        contEspGrupo = 0;

                        for (int r = 1; r <= 5; r++) {
                            entradaValida = false;

                            while (!entradaValida) {
                                System.out.print("Grupo " + g + " | Registro " + r + "/5 - Ingrese nivel alcanzado (0 a 100 puntos): ");
                                if (scanner.hasNextFloat()) {
                                    nivelAlcanzado = scanner.nextFloat();

                                    if (nivelAlcanzado >= 0.0f && nivelAlcanzado <= 100.0f) {
                                        entradaValida = true;
                                        registrosValidos++;
                                    } else {
                                        registrosRechazados++;
                                        System.out.println("[ERROR] Nivel alcanzado fuera de rango (0 - 100). Intento registrado como rechazado. Reintente.");
                                    }
                                } else {
                                    scanner.next();
                                    registrosRechazados++;
                                    System.out.println("[ERROR] Debe ingresar un valor numérico válido. Intento rechazado. Reintente.");
                                }
                            }

                            sumaGrupo += nivelAlcanzado;
                            sumaGlobal += nivelAlcanzado;

                            if (nivelAlcanzado > maxGrupo) {
                                maxGrupo = nivelAlcanzado;
                            }
                            if (nivelAlcanzado < minGrupo) {
                                minGrupo = nivelAlcanzado;
                            }

                            if (nivelAlcanzado > maxGlobal) {
                                maxGlobal = nivelAlcanzado;
                                grupoMax = g;
                            }
                            if (nivelAlcanzado < minGlobal) {
                                minGlobal = nivelAlcanzado;
                                grupoMin = g;
                            }

                            if (nivelAlcanzado >= 90.0f && (g % 2 == 0)) {
                                contEspGrupo++;
                                contEspGlobal++;
                                System.out.println("   -> [CONDICIÓN ESPECIAL] Participante cumple criterio especial (Período Par >= 90 pts).");
                            }

                            if (nivelAlcanzado >= 70.0f) {
                                if (g == 1) {
                                    contCatA++;
                                    System.out.println("   -> Clasificación: CATEGORÍA A");
                                } else {
                                    contCatB++;
                                    System.out.println("   -> Clasificación: CATEGORÍA B");
                                }
                            } else {
                                switch (g) {
                                    case 1:
                                    case 2:
                                        contCatC++;
                                        System.out.println("   -> Clasificación: CATEGORÍA C");
                                        break;
                                    default:
                                        contCatD++;
                                        System.out.println("   -> Clasificación: CATEGORÍA D");
                                        break;
                                }
                            }
                        }

                        promedioGrupo = sumaGrupo / 5.0f;
                        System.out.println("-------------------------------------------------------");
                        System.out.println("INFORME PARCIAL - GRUPO #" + g);
                        System.out.printf("Total puntos del grupo:    %.2f%n", sumaGrupo);
                        System.out.printf("Promedio del grupo:        %.2f%n", promedioGrupo);
                        System.out.printf("Nivel máximo del grupo:    %.2f%n", maxGrupo);
                        System.out.printf("Nivel mínimo del grupo:    %.2f%n", minGrupo);
                        System.out.println("Registros especiales:      " + contEspGrupo);

                        if (g > 1) {
                            diferenciaPeriodos = sumaGrupo - sumaPeriodoAnterior;
                            if (sumaPeriodoAnterior > 0.0f) {
                                porcentajeVariacion = (diferenciaPeriodos / sumaPeriodoAnterior) * 100.0f;
                            } else {
                                porcentajeVariacion = 0.0f;
                            }

                            System.out.println("COMPARACIÓN VS PERÍODO ANTERIOR (Grupo #" + (g - 1) + "):");
                            if (diferenciaPeriodos > 0.0f) {
                                System.out.printf("   -> Incremento de +%.2f pts (+%.2f%%)%n", diferenciaPeriodos, porcentajeVariacion);
                            } else if (diferenciaPeriodos < 0.0f) {
                                System.out.printf("   -> Decremento de %.2f pts (%.2f%%)%n", diferenciaPeriodos, porcentajeVariacion);
                            } else {
                                System.out.println("   -> Sin variación respecto al período anterior (0.00%)");
                            }
                        }
                        System.out.println("-------------------------------------------------------");

                        sumaPeriodoAnterior = sumaGrupo;
                    }

                    datosProcesados = true;
                    System.out.println("\nProcesamiento completado. Generando Informe General...");
                    break;

                case 2:
                    if (!datosProcesados) {
                        System.out.println("\n[AVISO] No hay datos procesados aún. Ejecute la opción 1 primero.\n");
                    }
                    break;

                case 3:
                    System.out.println("\nCerrando el sistema de manera controlada. ¡Hasta pronto!");
                    break;

                default:
                    System.out.println("\n[ERROR] Opción no válida. Por favor, ingrese 1, 2 o 3.\n");
                    break;
            }

            if ((opcionMenu == 1 || opcionMenu == 2) && datosProcesados) {
                if (registrosValidos > 0) {
                    promedioGlobal = sumaGlobal / (float) registrosValidos;
                    porcCatA = ((float) contCatA / (float) registrosValidos) * 100.0f;
                                        porcCatB = ((float) contCatB / (float) registrosValidos) * 100.0f;
                    porcCatC = ((float) contCatC / (float) registrosValidos) * 100.0f;
                    porcCatD = ((float) contCatD / (float) registrosValidos) * 100.0f;
                } else {
                    promedioGlobal = 0.0f;
                    porcCatA = 0.0f;
                    porcCatB = 0.0f;
                    porcCatC = 0.0f;
                    porcCatD = 0.0f;
                }

                System.out.println("\n=======================================================");
                System.out.println("             INFORME GENERAL CONSOLIDADO");
                System.out.println("=======================================================");
                System.out.println("Grupos (períodos) procesados: " + numGrupos);
                System.out.println("Registros válidos procesados: " + registrosValidos);
                System.out.println("Registros rechazados (error): " + registrosRechazados);
                System.out.println("-------------------------------------------------------");
                System.out.println("TOTALES Y EXTREMOS GLOBALES:");
                System.out.printf("Total Global (puntos):        %.2f%n", sumaGlobal);
                System.out.printf("Promedio Global:              %.2f%n", promedioGlobal);
                System.out.printf("Nivel Máximo Global:          %.2f pts (en Grupo #%d)%n", maxGlobal, grupoMax);
                System.out.printf("Nivel Mínimo Global:          %.2f pts (en Grupo #%d)%n", minGlobal, grupoMin);
                System.out.println("Total Registros Especiales:   " + contEspGlobal);
                System.out.println("-------------------------------------------------------");
                System.out.println("DISTRIBUCIÓN POR CLASIFICACIÓN:");
                System.out.printf("Categoría A: %d registros (%.2f%%)%n", contCatA, porcCatA);
                System.out.printf("Categoría B: %d registros (%.2f%%)%n", contCatB, porcCatB);
                System.out.printf("Categoría C: %d registros (%.2f%%)%n", contCatC, porcCatC);
                System.out.printf("Categoría D: %d registros (%.2f%%)%n", contCatD, porcCatD);
                System.out.println("=======================================================\n");
            }

        } while (opcionMenu != 3);

        scanner.close();
    }
}


