import java.util.Scanner;

public class Ejer763 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- DECLARACIÓN DE VARIABLES ---
        int opcionMenu = 0, numGrupos = 0, registrosValidos = 0, registrosRechazados = 0;
        int grupoMax = 0, grupoMin = 0, contEspGrupo = 0, contEspGlobal = 0;
        int contCatA = 0, contCatB = 0, contCatC = 0, contCatD = 0;

        float importe = 0.0f, impuesto = 0.0f, totalConImpuesto = 0.0f;
        final float tasaIVA = 0.15f; // 15% de IVA
        
        float sumaGrupo = 0.0f, promedioGrupo = 0.0f, maxGrupo = 0.0f, minGrupo = 0.0f;
        float sumaGlobal = 0.0f, promedioGlobal = 0.0f, maxGlobal = 0.0f, minGlobal = 0.0f;
        float porcCatA = 0.0f, porcCatB = 0.0f, porcCatC = 0.0f, porcCatD = 0.0f;
        
        float sumaPeriodoAnterior = 0.0f, diferenciaPeriodos = 0.0f, porcentajeVariacion = 0.0f;

        boolean datosProcesados = false;
        boolean entradaValida = false;

        // --- CICLO HACER-MIENTRAS (DO-WHILE) PARA EL MENÚ INTERACTIVO ---
        do {
            System.out.println("=======================================================");
            System.out.println("   SISTEMA INTEGRAL DE ADMINISTRACIÓN DE FACTURAS");
            System.out.println("=======================================================");
            System.out.println("1. Procesar nuevos grupos (períodos) de facturas");
            System.out.println("2. Consultar último informe general");
            System.out.println("3. Salir del sistema");
            System.out.println("-------------------------------------------------------");
            System.out.print("Seleccione una opción (1-3): ");

            // Validación para evitar caída del programa si ingresan letras en el menú
            if (scanner.hasNextInt()) {
                opcionMenu = scanner.nextInt();
            } else {
                scanner.next(); // Limpiar entrada inválida
                opcionMenu = -1;
            }

            switch (opcionMenu) {
                case 1:
                    // Reinicio controlado de acumuladores globales para nueva ejecución
                    sumaGlobal = 0.0f;
                    registrosValidos = 0;
                    registrosRechazados = 0;
                    maxGlobal = 0.0f;
                    minGlobal = 10001.0f * (1.0f + tasaIVA); // Límite superior posible con IVA
                    grupoMax = 0;
                    grupoMin = 0;
                    contEspGlobal = 0;
                    contCatA = 0;
                    contCatB = 0;
                    contCatC = 0;
                    contCatD = 0;
                    sumaPeriodoAnterior = 0.0f;

                    // Validación de cantidad de grupos mediante ciclo while
                    numGrupos = 0;
                    while (numGrupos <= 0) {
                        System.out.print("Ingrese la cantidad de grupos (períodos) a procesar (mínimo 1): ");
                        if (scanner.hasNextInt()) {
                            numGrupos = scanner.nextInt();
                            if (numGrupos <= 0) {
                                System.out.println("[ERROR] Debe ingresar al menos 1 grupo.");
                            }
                        } else {
                            scanner.next(); // Descartar entrada no numérica
                            System.out.println("[ERROR] Entrada inválida. Ingrese un número entero positivo.");
                        }
                    }

                    // --- CICLO FOR EXTERNO: RECORRE LOS GRUPOS / PERÍODOS ---
                    for (int g = 1; g <= numGrupos; g++) {
                        System.out.println("\n>>> PROCESANDO GRUPO / PERÍODO #" + g + " (5 registros) <<<");

                        // Inicialización de acumuladores y extremos del grupo actual
                        sumaGrupo = 0.0f;
                        maxGrupo = 0.0f;
                        minGrupo = 10001.0f * (1.0f + tasaIVA);
                        contEspGrupo = 0;

                        // --- CICLO FOR INTERNO: RECORRE LOS 5 REGISTROS DEL GRUPO ---
                        for (int r = 1; r <= 5; r++) {
                            entradaValida = false;

                            // --- CICLO WHILE: VALIDACIÓN DE ENTRADA SIN PERDER DATOS ---
                            while (!entradaValida) {
                                System.out.print("Grupo " + g + " | Registro " + r + "/5 - Ingrese importe ($1 a $10000): ");
                                
                                if (scanner.hasNextFloat()) {
                                    importe = scanner.nextFloat();

                                    // Condicional doble para control de límites
                                    if (importe >= 1.0f && importe <= 10000.0f) {
                                        entradaValida = true;
                                        registrosValidos++;
                                    } else {
                                        registrosRechazados++;
                                        System.out.println("[ERROR] Importe fuera de rango ($1 - $10000). Intento registrado como rechazado. Reintente.");
                                    }
                                } else {
                                    scanner.next(); // Limpiar buffer si ingresan texto
                                    registrosRechazados++;
                                    System.out.println("[ERROR] Debe ingresar un valor numérico válido. Intento rechazado. Reintente.");
                                }
                            }

                            // Cálculos financieros del registro
                            impuesto = importe * tasaIVA;
                            totalConImpuesto = importe + impuesto;

                            // Acumuladores independientes
                            sumaGrupo += totalConImpuesto;
                            sumaGlobal += totalConImpuesto;

                            // Detección de valores extremos (Máximos y Mínimos por grupo y globales)
                            if (totalConImpuesto > maxGrupo) {
                                maxGrupo = totalConImpuesto;
                            }
                            if (totalConImpuesto < minGrupo) {
                                minGrupo = totalConImpuesto;
                            }

                            if (totalConImpuesto > maxGlobal) {
                                maxGlobal = totalConImpuesto;
                                grupoMax = g;
                            }
                            if (totalConImpuesto < minGlobal) {
                                minGlobal = totalConImpuesto;
                                grupoMin = g;
                            }

                            // Condicional simple: Identificación de condiciones especiales
                            if (importe >= 8000.0f && (g % 2 == 0)) {
                                contEspGrupo++;
                                contEspGlobal++;
                                System.out.println("   -> [ALERTA ESPECIAL] Registro califica para auditoría prioritaria (Período Par >= $8000).");
                            }

                            // --- SISTEMA DE CLASIFICACIÓN (CONDICIONALES ANIDADOS Y MÚLTIPLES) ---
                            if (totalConImpuesto > 5000.0f) {
                                if (g == 1) {
                                    contCatA++;
                                    System.out.println("   -> Clasificación: CATEGORÍA A (Alto Impacto - Período Inicial)");
                                } else {
                                    contCatB++;
                                    System.out.println("   -> Clasificación: CATEGORÍA B (Alto Impacto - Período Consolidado)");
                                }
                            } else {
                                switch (g) {
                                    case 1:
                                    case 2:
                                        contCatC++;
                                        System.out.println("   -> Clasificación: CATEGORÍA C (Operación Estándar - Fase Temprana)");
                                        break;
                                    default:
                                        contCatD++;
                                        System.out.println("   -> Clasificación: CATEGORÍA D (Operación Estándar - Fase Avanzada)");
                                        break;
                                }
                            }
                        } // Fin ciclo interno (5 registros)

                        // --- INFORME PARCIAL AL FINALIZAR CADA GRUPO ---
                        promedioGrupo = sumaGrupo / 5.0f;
                        System.out.println("-------------------------------------------------------");
                        System.out.println("INFORME PARCIAL - GRUPO #" + g);
                        System.out.printf("Total recaudado (con IVA): $%.2f%n", sumaGrupo);
                        System.out.printf("Promedio por factura:      $%.2f%n", promedioGrupo);
                        System.out.printf("Factura máxima del grupo:  $%.2f%n", maxGrupo);
                        System.out.printf("Factura mínima del grupo:  $%.2f%n", minGrupo);
                        System.out.println("Registros especiales:      " + contEspGrupo);

                        // Módulo de comparación entre períodos consecutivos
                        if (g > 1) {
                            diferenciaPeriodos = sumaGrupo - sumaPeriodoAnterior;
                            if (sumaPeriodoAnterior > 0.0f) {
                                porcentajeVariacion = (diferenciaPeriodos / sumaPeriodoAnterior) * 100.0f;
                            } else {
                                porcentajeVariacion = 0.0f;
                            }

                            System.out.println("COMPARACIÓN VS PERÍODO ANTERIOR (Grupo #" + (g - 1) + "):");
                            if (diferenciaPeriodos > 0.0f) {
                                System.out.printf("   -> Crecimiento de +$%.2f (+%.2f%%)%n", diferenciaPeriodos, porcentajeVariacion);
                            } else if (diferenciaPeriodos < 0.0f) {
                                System.out.printf("   -> Decremento de $%.2f (%.2f%%)%n", diferenciaPeriodos, porcentajeVariacion);
                            } else {
                                System.out.println("   -> Sin variación respecto al período anterior (0.00%)");
                            }
                        }
                        System.out.println("-------------------------------------------------------");

                        // Guardar total actual para compararlo con el siguiente grupo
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

            // --- INFORME GENERAL (Se muestra tras procesar en Opción 1 o al consultar en Opción 2) ---
            if ((opcionMenu == 1 || opcionMenu == 2) && datosProcesados) {
                // Protección estricta contra división entre cero y conversión explícita a float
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
                System.out.printf("Monto Total Global (c/IVA):   $%.2f%n", sumaGlobal);
                System.out.printf("Promedio Global por factura:  $%.2f%n", promedioGlobal);
                System.out.printf("Factura Máxima Global:        $%.2f (en Grupo #%d)%n", maxGlobal, grupoMax);
                System.out.printf("Factura Mínima Global:        $%.2f (en Grupo #%d)%n", minGlobal, grupoMin);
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
                                