import java.util.Scanner;

public class Ejer770 {

    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);

        int opcionMenu = 0, numGrupos = 0, g = 0, r = 0;
        int registrosGrupo = 5;
        float unidades = 0.0f, sumaGrupo = 0.0f, maxGrupo = 0.0f, minGrupo = 0.0f, promedioGrupo = 0.0f;
        float sumaGeneral = 0.0f, maxGeneral = 0.0f, minGeneral = 0.0f, promedioGeneral = 0.0f;
        int especialesGrupo = 0, especialesGeneral = 0;
        int catAlta = 0, catMedia = 0, catBaja = 0;
        int totalValidos = 0, totalRechazados = 0;
        float porcAlta = 0.0f, porcMedia = 0.0f, porcBaja = 0.0f, porcRechazados = 0.0f;
        int mejorGrupo = 0, peorGrupo = 0;
        float mejorPromedio = 0.0f, peorPromedio = 0.0f;
        boolean datosGuardados = false;

        do {
            System.out.println("\n================================================");
            System.out.println("    SISTEMA INTEGRAL DE SUPERVISION PRODUCCION  ");
            System.out.println("================================================");
            System.out.println("1. Registrar y validar produccion por grupos");
            System.out.println("2. Consultar ultimos resultados");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion (1-3): ");
            opcionMenu = sn.nextInt();

            switch (opcionMenu) {
                case 1:
                    System.out.print("Ingrese la cantidad de grupos a procesar: ");
                    numGrupos = sn.nextInt();

                    while (numGrupos <= 0) {
                        System.out.print("Error: ingrese al menos 1 grupo. Intente de nuevo: ");
                        numGrupos = sn.nextInt();
                    }

                    // Reinicio de acumuladores y contadores generales en cada ejecucion
                    sumaGeneral = 0.0f;
                    maxGeneral = 0.0f;
                    minGeneral = 0.0f;
                    especialesGeneral = 0;
                    catAlta = 0;
                    catMedia = 0;
                    catBaja = 0;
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
                            System.out.print("Grupo " + g + " | Registro " + r + " (10 a 2000 unidades): ");
                            unidades = sn.nextFloat();

                            while (unidades < 10.0f || unidades > 2000.0f) {
                                totalRechazados++;
                                System.out.println("Error: la produccion debe estar entre 10 y 2000 unidades.");
                                System.out.print("Ingrese nuevamente el registro " + r + ": ");
                                unidades = sn.nextFloat();
                            }

                            sumaGrupo += unidades;
                            sumaGeneral += unidades;
                            totalValidos++;

                            // Maximos y minimos del grupo
                            if (r == 1) {
                                maxGrupo = unidades;
                                minGrupo = unidades;
                            } else {
                                if (unidades > maxGrupo) maxGrupo = unidades;
                                if (unidades < minGrupo) minGrupo = unidades;
                            }

                            // Maximos y minimos globales
                            if (totalValidos == 1) {
                                maxGeneral = unidades;
                                minGeneral = unidades;
                            } else {
                                if (unidades > maxGeneral) maxGeneral = unidades;
                                if (unidades < minGeneral) minGeneral = unidades;
                            }

                            // Clasificacion con condicionales simples, dobles, multiples y anidadas
                            if (unidades >= 1200.0f) {
                                catAlta++;
                                if (g == 1) {
                                    System.out.println("   -> Produccion Alta - Linea Principal");
                                } else {
                                    System.out.println("   -> Produccion Alta - Linea Secundaria");
                                }

                                // Condicion especial: produccion pico (>= 1800 unidades)
                                if (unidades >= 1800.0f) {
                                    especialesGrupo++;
                                    especialesGeneral++;
                                    System.out.println("   -> [Condicion Especial]: Rendimiento pico auditado (>= 1800 u).");
                                }
                            } else {
                                if (unidades >= 500.0f) {
                                    catMedia++;
                                    switch (r) {
                                        case 1:
                                            System.out.println("   -> Produccion Media - Arranque de turno");
                                            break;
                                        case 5:
                                            System.out.println("   -> Produccion Media - Cierre de turno");
                                            break;
                                        default:
                                            System.out.println("   -> Produccion Media - Ritmo estable");
                                            break;
                                    }
                                } else {
                                    catBaja++;
                                    System.out.println("   -> Produccion Baja (< 500 unidades)");
                                }
                            }
                        }

                        promedioGrupo = sumaGrupo / registrosGrupo;

                        // Comparacion de resultados entre grupos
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

                        // Informe parcial al finalizar cada grupo
                        System.out.println("\n>>> INFORME PARCIAL - GRUPO #" + g + " <<<");
                        System.out.println("Total unidades del grupo: " + String.format("%.2f", sumaGrupo));
                        System.out.println("Promedio del grupo: " + String.format("%.2f", promedioGrupo));
                        System.out.println("Maximo del grupo: " + String.format("%.2f", maxGrupo) + " | Minimo del grupo: " + String.format("%.2f", minGrupo));
                        System.out.println("Operaciones especiales (>= 1800 u): " + especialesGrupo);
                    }

                    // Calculos finales protegidos contra division entre cero
                    if (totalValidos > 0) {
                        promedioGeneral = sumaGeneral / totalValidos;
                        porcAlta = (catAlta * 100.0f) / totalValidos;
                        porcMedia = (catMedia * 100.0f) / totalValidos;
                        porcBaja = (catBaja * 100.0f) / totalValidos;
                    }

                    if ((totalValidos + totalRechazados) > 0) {
                        porcRechazados = (totalRechazados * 100.0f) / (totalValidos + totalRechazados);
                    }

                    datosGuardados = true;

                    // Informe general
                    System.out.println("\n================================================");
                    System.out.println("         INFORME GENERAL DE PRODUCCION          ");
                    System.out.println("================================================");
                    System.out.println("Total unidades acumuladas: " + String.format("%.2f", sumaGeneral));
                    System.out.println("Promedio general: " + String.format("%.2f", promedioGeneral));
                    System.out.println("Maximo global: " + String.format("%.2f", maxGeneral));
                    System.out.println("Minimo global: " + String.format("%.2f", minGeneral));
                    System.out.println("------------------------------------------------");
                    System.out.println("Produccion Alta (>= 1200): " + catAlta + " (" + String.format("%.2f", porcAlta) + "%)");
                    System.out.println("Produccion Media (500 - 1199): " + catMedia + " (" + String.format("%.2f", porcMedia) + "%)");
                    System.out.println("Produccion Baja (< 500): " + catBaja + " (" + String.format("%.2f", porcBaja) + "%)");
                    System.out.println("Operaciones especiales (>= 1800): " + especialesGeneral);
                    System.out.println("------------------------------------------------");
                    System.out.println("Registros validos: " + totalValidos);
                    System.out.println("Registros rechazados: " + totalRechazados + " (" + String.format("%.2f", porcRechazados) + "%)");
                    System.out.println("Grupo con mayor promedio: Grupo #" + mejorGrupo + " (" + String.format("%.2f", mejorPromedio) + ")");
                    System.out.println("Grupo con menor promedio: Grupo #" + peorGrupo + " (" + String.format("%.2f", peorPromedio) + ")");
                    System.out.println("================================================");
                    break;

                case 2:
                    if (datosGuardados) {
                        System.out.println("\n--- CONSULTA DE ULTIMOS RESULTADOS ---");
                        System.out.println("Total acumulado: " + String.format("%.2f", sumaGeneral));
                        System.out.println("Promedio general: " + String.format("%.2f", promedioGeneral));
                        System.out.println("Maximo global: " + String.format("%.2f", maxGeneral) + " | Minimo global: " + String.format("%.2f", minGeneral));
                        System.out.println("Alta: " + catAlta + " | Media: " + catMedia + " | Baja: " + catBaja);
                        System.out.println("Operaciones especiales: " + especialesGeneral);
                        System.out.println("Validos: " + totalValidos + " | Rechazados: " + totalRechazados);
                        System.out.println("Mejor grupo: #" + mejorGrupo + " | Peor grupo: #" + peorGrupo);
                    } else {
                        System.out.println("Aviso: aun no hay datos registrados. Seleccione la opcion 1 primero.");
                    }
                    break;

                case 3:
                    System.out.println("Finalizando el sistema de supervision. Hasta pronto.");
                    break;

                default:
                    System.out.println("Error: opcion invalida. Elija entre 1 y 3.");
                    break;
            }

        } while (opcionMenu != 3);

        sn.close();
    }
}