import java.util.Scanner;

public class Ejer771 {

    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);

        int opcionMenu = 0, numGrupos = 0, g = 0, r = 0;
        int registrosGrupo = 5;
        float km = 0.0f, sumaGrupo = 0.0f, maxGrupo = 0.0f, minGrupo = 0.0f, promedioGrupo = 0.0f;
        float sumaGeneral = 0.0f, maxGeneral = 0.0f, minGeneral = 0.0f, promedioGeneral = 0.0f;
        int especialesGrupo = 0, especialesGeneral = 0;
        int catLarga = 0, catMedia = 0, catCorta = 0;
        int totalValidos = 0, totalRechazados = 0;
        float porcLarga = 0.0f, porcMedia = 0.0f, porcCorta = 0.0f, porcRechazados = 0.0f;
        int mejorGrupo = 0, peorGrupo = 0;
        float mejorPromedio = 0.0f, peorPromedio = 0.0f;
        boolean datosGuardados = false;

        do {
            System.out.println("\n================================================");
            System.out.println("      SISTEMA INTEGRAL DE VIAJES Y TRANSPORTE   ");
            System.out.println("================================================");
            System.out.println("1. Registrar y validar distancias de viajes");
            System.out.println("2. Consultar últimos resultados");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción (1-3): ");
            opcionMenu = sn.nextInt();

            switch (opcionMenu) {
                case 1:
                    System.out.print("Ingrese la cantidad de grupos a procesar: ");
                    numGrupos = sn.nextInt();

                    while (numGrupos <= 0) {
                        System.out.print("Error: ingrese al menos 1 grupo. Intente de nuevo: ");
                        numGrupos = sn.nextInt();
                    }

                    // Reinicio de acumuladores y contadores generales en cada ejecución
                    sumaGeneral = 0.0f;
                    maxGeneral = 0.0f;
                    minGeneral = 0.0f;
                    especialesGeneral = 0;
                    catLarga = 0;
                    catMedia = 0;
                    catCorta = 0;
                    totalValidos = 0;
                    totalRechazados = 0;
                    mejorGrupo = 0;
                    peorGrupo = 0;
                    mejorPromedio = 0.0f;
                    peorPromedio = 0.0f;

                    for (g = 1; g <= numGrupos; g++) {
                        System.out.println("\n--- PROCESANDO GRUPO #" + g + " ---");

                        sumaGrupo = 0.0f;
                        maxGrupo = 0.0f;
                        minGrupo = 0.0f;
                        especialesGrupo = 0;

                        for (r = 1; r <= registrosGrupo; r++) {
                            System.out.print("Grupo " + g + " | Registro " + r + " (1 a 500 km): ");
                            km = sn.nextFloat();

                            while (km < 1.0f || km > 500.0f) {
                                totalRechazados++;
                                System.out.println("Error: la distancia debe estar entre 1 y 500 km.");
                                System.out.print("Ingrese nuevamente el registro " + r + ": ");
                                km = sn.nextFloat();
                            }

                            sumaGrupo += km;
                            sumaGeneral += km;
                            totalValidos++;

                            // Máximos y mínimos del grupo
                            if (r == 1) {
                                maxGrupo = km;
                                minGrupo = km;
                            } else {
                                if (km > maxGrupo) maxGrupo = km;
                                if (km < minGrupo) minGrupo = km;
                            }

                            // Máximos y mínimos globales
                            if (totalValidos == 1) {
                                maxGeneral = km;
                                minGeneral = km;
                            } else {
                                if (km > maxGeneral) maxGeneral = km;
                                if (km < minGeneral) minGeneral = km;
                            }

                            // Clasificación con condicionales simples, dobles, múltiples y anidadas
                            if (km >= 300.0f) {
                                catLarga++;
                                if (g == 1) {
                                    System.out.println("   -> Ruta Larga Principal (Grupo inicial)");
                                } else {
                                    System.out.println("   -> Ruta Larga Interprovincial");
                                }

                                // Condición especial: viajes de alta exigencia (>= 450 km)
                                if (km >= 450.0f) {
                                    especialesGrupo++;
                                    especialesGeneral++;
                                    System.out.println("   -> [Condición Especial]: Operación de largo alcance (>= 450 km).");
                                }
                            } else {
                                if (km >= 100.0f) {
                                    catMedia++;
                                    switch (r) {
                                        case 1:
                                            System.out.println("   -> Ruta Media - Inicio de turno");
                                            break;
                                        case 5:
                                            System.out.println("   -> Ruta Media - Cierre de turno");
                                            break;
                                        default:
                                            System.out.println("   -> Ruta Media - Operación regular");
                                            break;
                                    }
                                } else {
                                    catCorta++;
                                    System.out.println("   -> Ruta Corta / Urbana (< 100 km)");
                                }
                            }
                        }

                        promedioGrupo = sumaGrupo / registrosGrupo;

                        // Comparación de rendimiento entre grupos
                        if (g == 1) {
                            mejorGrupo = 1;
                            peorGrupo = 1;
                            mejorPromedio = promedioGrupo;
                            peorPromedio = promedioGrupo;
                        } else {
                            if (promedioGrupo > mejorPromedio) {
                                mejorPromedio = promedioGrupo;
                                mejorGrupo = g;
                            }
                            if (promedioGrupo < peorPromedio) {
                                peorPromedio = promedioGrupo;
                                peorGrupo = g;
                            }
                        }

                        // Informe parcial del grupo
                        System.out.println("\n>>> INFORME PARCIAL - GRUPO #" + g + " <<<");
                        System.out.println("Total km del grupo: " + String.format("%.2f", sumaGrupo) + " km");
                        System.out.println("Promedio del grupo: " + String.format("%.2f", promedioGrupo) + " km");
                        System.out.println("Máximo del grupo: " + String.format("%.2f", maxGrupo) + " km | Mínimo del grupo: " + String.format("%.2f", minGrupo) + " km");
                        System.out.println("Operaciones especiales (>= 450 km): " + especialesGrupo);
                    }

                    // Cálculos finales protegidos contra división entre cero
                    if (totalValidos > 0) {
                        promedioGeneral = sumaGeneral / totalValidos;
                        porcLarga = (catLarga * 100.0f) / totalValidos;
                        porcMedia = (catMedia * 100.0f) / totalValidos;
                        porcCorta = (catCorta * 100.0f) / totalValidos;
                    }

                    if ((totalValidos + totalRechazados) > 0) {
                        porcRechazados = (totalRechazados * 100.0f) / (totalValidos + totalRechazados);
                    }

                    datosGuardados = true;

                    // Informe general
                    System.out.println("\n================================================");
                    System.out.println("         INFORME GENERAL DE OPERACIONES         ");
                    System.out.println("================================================");
                    System.out.println("Distancia total acumulada: " + String.format("%.2f", sumaGeneral) + " km");
                    System.out.println("Promedio general: " + String.format("%.2f", promedioGeneral) + " km");
                    System.out.println("Distancia máxima global: " + String.format("%.2f", maxGeneral) + " km");
                    System.out.println("Distancia mínima global: " + String.format("%.2f", minGeneral) + " km");
                    System.out.println("------------------------------------------------");
                    System.out.println("Ruta Larga (>= 300 km): " + catLarga + " (" + String.format("%.2f", porcLarga) + "%)");
                    System.out.println("Ruta Media (100 - 299 km): " + catMedia + " (" + String.format("%.2f", porcMedia) + "%)");
                    System.out.println("Ruta Corta (< 100 km): " + catCorta + " (" + String.format("%.2f", porcCorta) + "%)");
                    System.out.println("Operaciones especiales (>= 450 km): " + especialesGeneral);
                    System.out.println("------------------------------------------------");
                    System.out.println("Registros válidos: " + totalValidos);
                    System.out.println("Registros rechazados: " + totalRechazados + " (" + String.format("%.2f", porcRechazados) + "%)");
                    System.out.println("Grupo con mayor promedio: Grupo #" + mejorGrupo + " (" + String.format("%.2f", mejorPromedio) + " km)");
                    System.out.println("Grupo con menor promedio: Grupo #" + peorGrupo + " (" + String.format("%.2f", peorPromedio) + " km)");
                    System.out.println("================================================");
                    break;

                case 2:
                    if (datosGuardados) {
                        System.out.println("\n--- CONSULTA DE ÚLTIMOS RESULTADOS ---");
                        System.out.println("Total acumulado: " + String.format("%.2f", sumaGeneral) + " km");
                        System.out.println("Promedio general: " + String.format("%.2f", promedioGeneral) + " km");
                        System.out.println("Máximo global: " + String.format("%.2f", maxGeneral) + " km | Mínimo global: " + String.format("%.2f", minGeneral) + " km");
                        System.out.println("Larga: " + catLarga + " | Media: " + catMedia + " | Corta: " + catCorta);
                        System.out.println("Operaciones especiales: " + especialesGeneral);
                        System.out.println("Válidos: " + totalValidos + " | Rechazados: " + totalRechazados);
                        System.out.println("Mejor grupo: #" + mejorGrupo + " | Peor grupo: #" + peorGrupo);
                    } else {
                        System.out.println("Aviso: aún no hay datos registrados. Seleccione la opción 1 primero.");
                    }
                    break;

                case 3:
                    System.out.println("Saliendo del sistema de transporte. ¡Hasta pronto!");
                    break;

                default:
                    System.out.println("Error: opción inválida. Elija entre 1 y 3.");
                    break;
            }

        } while (opcionMenu != 3);

        sn.close();
    }
}