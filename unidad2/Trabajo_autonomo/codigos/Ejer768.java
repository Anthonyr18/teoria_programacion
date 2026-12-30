import java.util.Scanner;

public class Ejer768 {

    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);

        // Inicialización de variables en 0
        int opcion = 0, numGrupos = 0, g = 0, r = 0, stock = 0;
        int registrosGrupo = 5;
        int sumaGrupo = 0, maxGrupo = 0, minGrupo = 0, especialesGrupo = 0;
        float promedioGrupo = 0.0f;
        int sumaGeneral = 0, maxGeneral = 0, minGeneral = 0, especialesGeneral = 0;
        float promedioGeneral = 0.0f;
        int catAlta = 0, catMedia = 0, catBaja = 0;
        int totalValidos = 0, totalRechazados = 0;
        float porcAlta = 0.0f, porcMedia = 0.0f, porcBaja = 0.0f, porcRechazados = 0.0f;
        int mejorGrupo = 0, peorGrupo = 0;
        float mejorPromedio = 0.0f, peorPromedio = 0.0f;
        boolean datosRegistrados = false;

        // Ciclo Hacer-Mientras para el menú interactivo
        do {
            System.out.println("\n================================================");
            System.out.println("     SISTEMA DE CONTROL DE EXISTENCIAS          ");
            System.out.println("================================================");
            System.out.println("1. Registrar y procesar stock por grupos");
            System.out.println("2. Consultar últimos resultados");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción (1-3): ");
            opcion = sn.nextInt();

            // Condicional múltiple para controlar opciones del menú
            switch (opcion) {
                case 1:
                    System.out.print("Ingrese la cantidad de grupos a procesar: ");
                    numGrupos = sn.nextInt();

                    // Validación de grupos con ciclo Mientras
                    while (numGrupos <= 0) {
                        System.out.print("Error: debe ingresar al menos 1 grupo. Intente de nuevo: ");
                        numGrupos = sn.nextInt();
                    }

                    sumaGeneral = 0;
                    maxGeneral = 0;
                    minGeneral = 0;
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

                    // Ciclos Para anidados para procesar grupos y sus 5 registros
                    for (g = 1; g <= numGrupos; g++) {
                        System.out.println("\n--- PROCESANDO GRUPO #" + g + " ---");

                        sumaGrupo = 0;
                        maxGrupo = 0;
                        minGrupo = 0;
                        especialesGrupo = 0;

                        for (r = 1; r <= registrosGrupo; r++) {
                            System.out.print("Grupo " + g + " | Producto " + r + " (0 - 1000 unidades): ");
                            stock = sn.nextInt();

                            // Validación de rango permitido (0 a 1000) sin perder datos previos
                            while (stock < 0 || stock > 1000) {
                                totalRechazados++;
                                System.out.println("Error: el stock debe estar entre 0 y 1000 unidades.");
                                System.out.print("Ingrese nuevamente el stock para Producto " + r + ": ");
                                stock = sn.nextInt();
                            }

                            sumaGrupo += stock;
                            sumaGeneral += stock;
                            totalValidos++;

                            // Detección de valores extremos (máximos y mínimos)
                            if (r == 1) {
                                maxGrupo = stock;
                                minGrupo = stock;
                            } else {
                                if (stock > maxGrupo) maxGrupo = stock;
                                if (stock < minGrupo) minGrupo = stock;
                            }

                            if (totalValidos == 1) {
                                maxGeneral = stock;
                                minGeneral = stock;
                            } else {
                                if (stock > maxGeneral) maxGeneral = stock;
                                if (stock < minGeneral) minGeneral = stock;
                            }

                            // Clasificación mediante condicionales dobles y anidadas
                            if (stock >= 700) {
                                catAlta++;
                                if (g == 1) {
                                    System.out.println("   -> Clasificación: Stock Alto A+ (Bodega Central)");
                                } else {
                                    System.out.println("   -> Clasificación: Stock Alto A (Bodega Auxiliar)");
                                }

                                // Identificación de condición especial (>= 900 unidades)
                                if (stock >= 900) {
                                    especialesGrupo++;
                                    especialesGeneral++;
                                    System.out.println("   -> [Condición Especial]: Capacidad máxima alcanzada.");
                                }
                            } else if (stock >= 200) {
                                catMedia++;
                                if (r == 5) {
                                    System.out.println("   -> Clasificación: Stock Normal B+ (Cierre de Lote)");
                                } else {
                                    System.out.println("   -> Clasificación: Stock Normal B");
                                }
                            } else {
                                catBaja++;
                                System.out.println("   -> Clasificación: Stock Crítico C (Requiere Reposición)");
                            }
                        }

                        promedioGrupo = (float) sumaGrupo / registrosGrupo;

                        // Comparación de resultados entre grupos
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
                        System.out.println("Total unidades del grupo: " + sumaGrupo);
                        System.out.println("Promedio del grupo: " + String.format("%.2f", promedioGrupo));
                        System.out.println("Stock máximo: " + maxGrupo + " | Stock mínimo: " + minGrupo);
                        System.out.println("Registros especiales (>=900): " + especialesGrupo);
                    }

                    // Cálculos finales evitando división entre cero
                    if (totalValidos > 0) {
                        promedioGeneral = (float) sumaGeneral / totalValidos;
                        porcAlta = (catAlta * 100.0f) / totalValidos;
                        porcMedia = (catMedia * 100.0f) / totalValidos;
                        porcBaja = (catBaja * 100.0f) / totalValidos;
                    }

                    if ((totalValidos + totalRechazados) > 0) {
                        porcRechazados = (totalRechazados * 100.0f) / (totalValidos + totalRechazados);
                    }

                    datosRegistrados = true;

                    // Informe general al finalizar todo el proceso
                    System.out.println("\n================================================");
                    System.out.println("          INFORME GENERAL DE EXISTENCIAS        ");
                    System.out.println("================================================");
                    System.out.println("Total general de unidades: " + sumaGeneral);
                    System.out.println("Promedio general: " + String.format("%.2f", promedioGeneral));
                    System.out.println("Stock máximo global: " + maxGeneral);
                    System.out.println("Stock mínimo global: " + minGeneral);
                    System.out.println("------------------------------------------------");
                    System.out.println("Stock Alto (>=700): " + catAlta + " (" + String.format("%.2f", porcAlta) + "%)");
                    System.out.println("Stock Normal (200-699): " + catMedia + " (" + String.format("%.2f", porcMedia) + "%)");
                    System.out.println("Stock Crítico (<200): " + catBaja + " (" + String.format("%.2f", porcBaja) + "%)");
                    System.out.println("Registros especiales (>=900): " + especialesGeneral);
                    System.out.println("------------------------------------------------");
                    System.out.println("Registros válidos: " + totalValidos);
                    System.out.println("Registros rechazados: " + totalRechazados + " (" + String.format("%.2f", porcRechazados) + "%)");
                    System.out.println("Grupo con mayor promedio: Grupo #" + mejorGrupo + " (" + String.format("%.2f", mejorPromedio) + ")");
                    System.out.println("Grupo con menor promedio: Grupo #" + peorGrupo + " (" + String.format("%.2f", peorPromedio) + ")");
                    System.out.println("================================================");
                    break;

                // Consulta de resultados previos
                case 2:
                    if (datosRegistrados) {
                        System.out.println("\n--- CONSULTA DE ÚLTIMOS RESULTADOS ---");
                        System.out.println("Total unidades: " + sumaGeneral);
                        System.out.println("Promedio general: " + String.format("%.2f", promedioGeneral));
                        System.out.println("Máximo: " + maxGeneral + " | Mínimo: " + minGeneral);
                        System.out.println("Alto: " + catAlta + " | Normal: " + catMedia + " | Crítico: " + catBaja);
                        System.out.println("Rechazados: " + totalRechazados);
                        System.out.println("Mejor grupo: #" + mejorGrupo + " | Peor grupo: #" + peorGrupo);
                    } else {
                        System.out.println("Aviso: Aún no se han procesado datos. Use la opción 1 primero.");
                    }
                    break;

                case 3:
                    System.out.println("Finalizando el sistema. ¡Hasta pronto!");
                    break;

                default:
                    System.out.println("Error: Opción no válida. Seleccione entre 1 y 3.");
                    break;
            }

        } while (opcion != 3);

        sn.close();
    }
}