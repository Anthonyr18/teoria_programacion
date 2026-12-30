import java.util.Scanner;

public class Ejer772 {

    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);

        int opcionMenu = 0, numGrupos = 0, g = 0, r = 0;
        int registrosGrupo = 5;
        float libros = 0.0f, sumaGrupo = 0.0f, maxGrupo = 0.0f, minGrupo = 0.0f, promedioGrupo = 0.0f;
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
            System.out.println("   SISTEMA INTEGRAL DE PRESTAMOS BIBLIOGRAFICOS ");
            System.out.println("================================================");
            System.out.println("1. Registrar y validar prestamos por grupos");
            System.out.println("2. Consultar ultimos resultados");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion (1-3): ");
            opcionMenu = sn.nextInt();

            switch (opcionMenu) {
                case 1:
                    System.out.print("Ingrese la cantidad de grupos de lectores a procesar: ");
                    numGrupos = sn.nextInt();

                    while (numGrupos <= 0) {
                        System.out.print("Error: ingrese al menos 1 grupo. Intente de nuevo: ");
                        numGrupos = sn.nextInt();
                    }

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
                        System.out.println("\n--- PROCESANDO GRUPO DE LECTORES #" + g + " ---");

                        sumaGrupo = 0.0f;
                        maxGrupo = 0.0f;
                        minGrupo = 0.0f;
                        especialesGrupo = 0;

                        for (r = 1; r <= registrosGrupo; r++) {
                            System.out.print("Grupo " + g + " | Registro " + r + " (0 a 30 libros): ");
                            libros = sn.nextFloat();

                            while (libros < 0.0f || libros > 30.0f) {
                                totalRechazados++;
                                System.out.println("Error: la cantidad debe estar entre 0 y 30 libros.");
                                System.out.print("Ingrese nuevamente el registro " + r + ": ");
                                libros = sn.nextFloat();
                            }

                            sumaGrupo += libros;
                            sumaGeneral += libros;
                            totalValidos++;

                            if (r == 1) {
                                maxGrupo = libros;
                                minGrupo = libros;
                            } else {
                                if (libros > maxGrupo) maxGrupo = libros;
                                if (libros < minGrupo) minGrupo = libros;
                            }

                            if (totalValidos == 1) {
                                maxGeneral = libros;
                                minGeneral = libros;
                            } else {
                                if (libros > maxGeneral) maxGeneral = libros;
                                if (libros < minGeneral) minGeneral = libros;
                            }

                            if (libros >= 15.0f) {
                                catAlta++;
                                if (g == 1) {
                                    System.out.println("   -> Demanda Alta - Coleccion General");
                                } else {
                                    System.out.println("   -> Demanda Alta - Coleccion Especializada");
                                }

                                if (libros >= 25.0f) {
                                    especialesGrupo++;
                                    especialesGeneral++;
                                    System.out.println("   -> [Condicion Especial]: Prestamo intensivo auditado (>= 25 libros).");
                                }
                            } else {
                                if (libros >= 5.0f) {
                                    catMedia++;
                                    switch (r) {
                                        case 1:
                                            System.out.println("   -> Demanda Media - Apertura de jornada");
                                            break;
                                        case 5:
                                            System.out.println("   -> Demanda Media - Cierre de jornada");
                                            break;
                                        default:
                                            System.out.println("   -> Demanda Media - Circulacion regular");
                                            break;
                                    }
                                } else {
                                    catBaja++;
                                    System.out.println("   -> Demanda Baja (< 5 libros)");
                                }
                            }
                        }

                        promedioGrupo = sumaGrupo / registrosGrupo;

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

                        System.out.println("\n>>> INFORME PARCIAL - GRUPO #" + g + " <<<");
                        System.out.println("Total libros prestados del grupo: " + String.format("%.2f", sumaGrupo));
                        System.out.println("Promedio del grupo: " + String.format("%.2f", promedioGrupo) + " libros");
                        System.out.println("Maximo del grupo: " + String.format("%.2f", maxGrupo) + " | Minimo del grupo: " + String.format("%.2f", minGrupo));
                        System.out.println("Operaciones especiales (>= 25 libros): " + especialesGrupo);
                    }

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

                    System.out.println("\n================================================");
                    System.out.println("       INFORME GENERAL DE PRESTAMOS           ");
                    System.out.println("================================================");
                    System.out.println("Total libros acumulados: " + String.format("%.2f", sumaGeneral));
                    System.out.println("Promedio general: " + String.format("%.2f", promedioGeneral) + " libros");
                    System.out.println("Maximo global: " + String.format("%.2f", maxGeneral));
                    System.out.println("Minimo global: " + String.format("%.2f", minGeneral));
                    System.out.println("------------------------------------------------");
                    System.out.println("Demanda Alta (>= 15): " + catAlta + " (" + String.format("%.2f", porcAlta) + "%)");
                    System.out.println("Demanda Media (5 - 14): " + catMedia + " (" + String.format("%.2f", porcMedia) + "%)");
                    System.out.println("Demanda Baja (< 5): " + catBaja + " (" + String.format("%.2f", porcBaja) + "%)");
                    System.out.println("Operaciones especiales (>= 25): " + especialesGeneral);
                    System.out.println("------------------------------------------------");
                    System.out.println("Registros validos: " + totalValidos);
                    System.out.println("Registros rechazados: " + totalRechazados + " (" + String.format("%.2f", porcRechazados) + "%)");
                    System.out.println("Grupo con mayor promedio: Grupo #" + mejorGrupo + " (" + String.format("%.2f", mejorPromedio) + " libros)");
                    System.out.println("Grupo con menor promedio: Grupo #" + peorGrupo + " (" + String.format("%.2f", peorPromedio) + " libros)");
                    System.out.println("================================================");
                    break;

                case 2:
                    if (datosGuardados) {
                        System.out.println("\n--- CONSULTA DE ULTIMOS RESULTADOS ---");
                        System.out.println("Total acumulado: " + String.format("%.2f", sumaGeneral));
                        System.out.println("Promedio general: " + String.format("%.2f", promedioGeneral) + " libros");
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
                    System.out.println("Finalizando el sistema bibliografico. Hasta pronto.");
                    break;

                default:
                    System.out.println("Error: opcion invalida. Elija entre 1 y 3.");
                    break;
            }

        } while (opcionMenu != 3);

        sn.close();
    }
}