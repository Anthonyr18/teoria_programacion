import java.util.Scanner;

public class Ejer769 {

    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);

        // Inicialización de variables en 0
        int opcionMenu = 0, numGrupos = 0, g = 0, r = 0;
        int registrosGrupo = 5;
        float saldo = 0.0f, sumaGrupo = 0.0f, maxGrupo = 0.0f, minGrupo = 0.0f, promedioGrupo = 0.0f;
        float sumaGeneral = 0.0f, maxGeneral = 0.0f, minGeneral = 0.0f, promedioGeneral = 0.0f;
        int especialesGrupo = 0, especialesGeneral = 0;
        int catAlta = 0, catMedia = 0, catBaja = 0;
        int totalValidos = 0, totalRechazados = 0;
        float porcAlta = 0.0f, porcMedia = 0.0f, porcBaja = 0.0f, porcRechazados = 0.0f;
        int mejorGrupo = 0, peorGrupo = 0;
        float mejorPromedio = 0.0f, peorPromedio = 0.0f;
        boolean datosRegistrados = false;

        // Ciclo Hacer-Mientras para el menú interactivo
        do {
            System.out.println("\n================================================");
            System.out.println("   SISTEMA INTEGRAL DE TRANSACCIONES            ");
            System.out.println("================================================");
            System.out.println("1. Registrar y validar transacciones por grupos");
            System.out.println("2. Consultar últimos resultados");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción (1-3): ");
            opcionMenu = sn.nextInt();

            // Condicional múltiple para controlar opciones del menú
            switch (opcionMenu) {
                case 1:
                    System.out.print("Ingrese la cantidad de grupos de clientes a procesar: ");
                    numGrupos = sn.nextInt();

                    // Validación de grupos con ciclo Mientras
                    while (numGrupos <= 0) {
                        System.out.print("Error: debe ingresar al menos 1 grupo. Intente de nuevo: ");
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

                    // Ciclos Para anidados para procesar grupos y sus 5 registros
                    for (g = 1; g <= numGrupos; g++) {
                        System.out.println("\n--- PROCESANDO GRUPO DE CLIENTES #" + g + " ---");

                        sumaGrupo = 0.0f;
                        maxGrupo = 0.0f;
                        minGrupo = 0.0f;
                        especialesGrupo = 0;

                        for (r = 1; r <= registrosGrupo; r++) {
                            System.out.print("Grupo " + g + " | Cliente " + r + " ($0 - $10000): ");
                            saldo = sn.nextFloat();

                            // Validación de rango permitido ($0 a $10000) sin perder datos previos
                            while (saldo < 0.0f || saldo > 10000.0f) {
                                totalRechazados++;
                                System.out.println("Error: el saldo debe estar entre $0 y $10000.");
                                System.out.print("Ingrese nuevamente el saldo para Cliente " + r + ": ");
                                saldo = sn.nextFloat();
                            }

                            sumaGrupo += saldo;
                            sumaGeneral += saldo;
                            totalValidos++;

                            // Detección de valores extremos (máximos y mínimos)
                            if (r == 1) {
                                maxGrupo = saldo;
                                minGrupo = saldo;
                            } else {
                                if (saldo > maxGrupo) maxGrupo = saldo;
                                if (saldo < minGrupo) minGrupo = saldo;
                            }

                            if (totalValidos == 1) {
                                maxGeneral = saldo;
                                minGeneral = saldo;
                            } else {
                                if (saldo > maxGeneral) maxGeneral = saldo;
                                if (saldo < minGeneral) minGeneral = saldo;
                            }

                            // Clasificación mediante condicionales dobles y anidadas
                            if (saldo >= 7000.0f) {
                                catAlta++;
                                if (g == 1) {
                                    System.out.println("   -> Clasificación: Cuenta VIP A+ (Banca Preferencial)");
                                } else {
                                    System.out.println("   -> Clasificación: Cuenta Alta A (Banca Corporativa)");
                                }

                                // Identificación de condición especial (>= $9000)
                                if (saldo >= 9000.0f) {
                                    especialesGrupo++;
                                    especialesGeneral++;
                                    System.out.println("   -> [Condición Especial]: Operación de alto valor auditada.");
                                }
                            } else if (saldo >= 2000.0f) {
                                catMedia++;
                                if (r == 5) {
                                    System.out.println("   -> Clasificación: Cuenta Estándar B+ (Cierre de Lote)");
                                } else {
                                    System.out.println("   -> Clasificación: Cuenta Estándar B");
                                }
                            } else {
                                catBaja++;
                                System.out.println("   -> Clasificación: Cuenta Básica C (Saldo Reducido)");
                            }
                        }

                        promedioGrupo = sumaGrupo / registrosGrupo;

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
                        System.out.println("Saldo total del grupo: $" + String.format("%.2f", sumaGrupo));
                        System.out.println("Saldo promedio del grupo: $" + String.format("%.2f", promedioGrupo));
                        System.out.println("Saldo máximo: $" + String.format("%.2f", maxGrupo) + " | Saldo mínimo: $" + String.format("%.2f", minGrupo));
                        System.out.println("Operaciones especiales (>=$9000): " + especialesGrupo);
                    }

                    // Cálculos finales evitando división entre cero
                    if (totalValidos > 0) {
                        promedioGeneral = sumaGeneral / totalValidos;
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
                    System.out.println("        INFORME GENERAL DE TRANSACCIONES        ");
                    System.out.println("================================================");
                    System.out.println("Saldo total acumulado: $" + String.format("%.2f", sumaGeneral));
                    System.out.println("Promedio general: $" + String.format("%.2f", promedioGeneral));
                    System.out.println("Saldo máximo global: $" + String.format("%.2f", maxGeneral));
                    System.out.println("Saldo mínimo global: $" + String.format("%.2f", minGeneral));
                    System.out.println("------------------------------------------------");
                    System.out.println("Cuenta Alta (>=$7000): " + catAlta + " (" + String.format("%.2f", porcAlta) + "%)");
                    System.out.println("Cuenta Estándar ($2000-$6999): " + catMedia + " (" + String.format("%.2f", porcMedia) + "%)");
                    System.out.println("Cuenta Básica (<$2000): " + catBaja + " (" + String.format("%.2f", porcBaja) + "%)");
                    System.out.println("Operaciones especiales (>=$9000): " + especialesGeneral);
                    System.out.println("------------------------------------------------");
                    System.out.println("Registros válidos: " + totalValidos);
                    System.out.println("Registros rechazados: " + totalRechazados + " (" + String.format("%.2f", porcRechazados) + "%)");
                    System.out.println("Grupo con mayor promedio: Grupo #" + mejorGrupo + " ($" + String.format("%.2f", mejorPromedio) + ")");
                    System.out.println("Grupo con menor promedio: Grupo #" + peorGrupo + " ($" + String.format("%.2f", peorPromedio) + ")");
                    System.out.println("================================================");
                    break;

                // Consulta de resultados previos
                case 2:
                    if (datosRegistrados) {
                        System.out.println("\n--- CONSULTA DE ÚLTIMOS RESULTADOS ---");
                        System.out.println("Saldo total: $" + String.format("%.2f", sumaGeneral));
                        System.out.println("Promedio general: $" + String.format("%.2f", promedioGeneral));
                        System.out.println("Máximo: $" + String.format("%.2f", maxGeneral) + " | Mínimo: $" + String.format("%.2f", minGeneral));
                        System.out.println("Alta: " + catAlta + " | Estándar: " + catMedia + " | Básica: " + catBaja);
                        System.out.println("Rechazados: " + totalRechazados);
                        System.out.println("Mejor grupo: #" + mejorGrupo + " | Peor grupo: #" + peorGrupo);
                    } else {
                        System.out.println("Aviso: Aún no se han procesado datos. Use la opción 1 primero.");
                    }
                    break;

                case 3:
                    System.out.println("Finalizando el sistema financiero. ¡Hasta pronto!");
                    break;

                default:
                    System.out.println("Error: Opción no válida. Seleccione entre 1 y 3.");
                    break;
            }

        } while (opcionMenu != 3);

        sn.close();
    }
}