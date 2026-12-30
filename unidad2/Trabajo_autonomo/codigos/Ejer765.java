import java.util.Scanner;

public class Ejer765 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int opcionMenu = 0, numGrupos = 0, entregasRealizadas = 0;
        int registrosValidos = 0, registrosRechazados = 0, especialesGrupo = 0, especialesTotal = 0;
        int catA = 0, catB = 0, catC = 0, catD = 0;
        int sumaGrupo = 0, maxGrupo = 0, minGrupo = 0;
        int sumaTotal = 0, maxTotal = 0, minTotal = 0, grupoMax = 0, grupoMin = 0;
        int sumaPeriodoAnterior = 0, diferenciaPeriodos = 0;

        float promedioGrupo = 0, promedioTotal = 0, porcCatA = 0, porcCatB = 0, porcCatC = 0, porcCatD = 0, variacionPorcentaje = 0;
        boolean hayDatos = false;

        // Ciclo Hacer-Mientras (do-while) para el menu interactivo
        do {
            System.out.println("=== MENU PRINCIPAL ===");
            System.out.println("1. Ingresar entregas de repartidores");
            System.out.println("2. Consultar informe general");
            System.out.println("3. Salir");
            System.out.println("Seleccione una opcion:");
            opcionMenu = leer.nextInt();

            switch (opcionMenu) {
                case 1:
                    sumaTotal = 0;
                    registrosValidos = 0;
                    registrosRechazados = 0;
                    maxTotal = 0;
                    minTotal = 0;
                    grupoMax = 0;
                    grupoMin = 0;
                    especialesTotal = 0;
                    catA = 0;
                    catB = 0;
                    catC = 0;
                    catD = 0;
                    sumaPeriodoAnterior = 0;

                    System.out.println("Ingrese la cantidad de grupos (periodos):");
                    numGrupos = leer.nextInt();
                    while (numGrupos <= 0) {
                        System.out.println("Error. Ingrese un numero mayor a 0:");
                        numGrupos = leer.nextInt();
                    }

                    // Ciclo Para externo para recorrer grupos
                    for (int grupo = 1; grupo <= numGrupos; grupo++) {
                        System.out.println("--- GRUPO / PERIODO " + grupo + " ---");
                        sumaGrupo = 0;
                        maxGrupo = 0;
                        minGrupo = 0;
                        especialesGrupo = 0;

                        // Ciclo Para interno para los 5 registros
                        for (int registro = 1; registro <= 5; registro++) {
                            System.out.println("Grupo " + grupo + " - Registro " + registro + " (entregas realizadas entre 0 y 500 paquetes):");
                            entregasRealizadas = leer.nextInt();

                            // Ciclo Mientras para validar datos
                            while (entregasRealizadas < 0 || entregasRealizadas > 500) {
                                registrosRechazados++;
                                System.out.println("Error. Solo entre 0 y 500 paquetes. Ingrese de nuevo:");
                                entregasRealizadas = leer.nextInt();
                            }

                            registrosValidos++;
                            sumaGrupo = sumaGrupo + entregasRealizadas;
                            sumaTotal = sumaTotal + entregasRealizadas;

                            // Inicializar extremos del grupo con el primer registro
                            if (registro == 1) {
                                maxGrupo = entregasRealizadas;
                                minGrupo = entregasRealizadas;
                            } else {
                                if (entregasRealizadas > maxGrupo) {
                                    maxGrupo = entregasRealizadas;
                                }
                                if (entregasRealizadas < minGrupo) {
                                    minGrupo = entregasRealizadas;
                                }
                            }

                            // Inicializar extremos globales con el primer registro del primer grupo
                            if (grupo == 1 && registro == 1) {
                                maxTotal = entregasRealizadas;
                                minTotal = entregasRealizadas;
                                grupoMax = grupo;
                                grupoMin = grupo;
                            } else {
                                if (entregasRealizadas > maxTotal) {
                                    maxTotal = entregasRealizadas;
                                    grupoMax = grupo;
                                }
                                if (entregasRealizadas < minTotal) {
                                    minTotal = entregasRealizadas;
                                    grupoMin = grupo;
                                }
                            }

                            // Condicional simple: condicion especial
                            if (entregasRealizadas >= 400 && grupo % 2 == 0) {
                                especialesGrupo++;
                                especialesTotal++;
                                System.out.println("Registro cumple condicion especial");
                            }

                            // Condicionales dobles, multiples y anidados
                            if (entregasRealizadas >= 250) {
                                if (grupo == 1) {
                                    catA++;
                                    System.out.println("Clasificacion: Categoria A");
                                } else {
                                    catB++;
                                    System.out.println("Clasificacion: Categoria B");
                                }
                            } else {
                                switch (grupo) {
                                    case 1:
                                    case 2:
                                        catC++;
                                        System.out.println("Clasificacion: Categoria C");
                                        break;
                                    default:
                                        catD++;
                                        System.out.println("Clasificacion: Categoria D");
                                        break;
                                }
                            }
                        }

                        // Informe parcial al finalizar cada grupo
                        promedioGrupo = (float) sumaGrupo / 5;
                        System.out.println("INFORME PARCIAL GRUPO " + grupo);
                        System.out.println("Total paquetes del grupo: " + sumaGrupo);
                        System.out.println("Promedio del grupo: " + promedioGrupo);
                        System.out.println("Maximo del grupo: " + maxGrupo + " paquetes");
                        System.out.println("Minimo del grupo: " + minGrupo + " paquetes");
                        System.out.println("Registros especiales del grupo: " + especialesGrupo);

                        // Comparacion entre periodos
                        if (grupo > 1) {
                            diferenciaPeriodos = sumaGrupo - sumaPeriodoAnterior;
                            if (sumaPeriodoAnterior > 0) {
                                variacionPorcentaje = ((float) diferenciaPeriodos / sumaPeriodoAnterior) * 100;
                            } else {
                                variacionPorcentaje = 0;
                            }
                            System.out.println("Comparacion con periodo anterior: " + diferenciaPeriodos + " paquetes (" + variacionPorcentaje + "%)");
                        }
                        sumaPeriodoAnterior = sumaGrupo;
                    }

                    hayDatos = true;
                    break;

                case 2:
                    if (!hayDatos) {
                        System.out.println("Aun no hay datos procesados.");
                    }
                    break;

                case 3:
                    System.out.println("Sistema finalizado.");
                    break;

                default:
                    System.out.println("Opcion no valida.");
                    break;
            }

            // Informe general
            if ((opcionMenu == 1 || opcionMenu == 2) && hayDatos) {
                if (registrosValidos > 0) {
                    promedioTotal = (float) sumaTotal / registrosValidos;
                    porcCatA = ((float) catA / registrosValidos) * 100;
                    porcCatB = ((float) catB / registrosValidos) * 100;
                    porcCatC = ((float) catC / registrosValidos) * 100;
                    porcCatD = ((float) catD / registrosValidos) * 100;
                } else {
                    promedioTotal = 0;
                    porcCatA = 0;
                    porcCatB = 0;
                    porcCatC = 0;
                    porcCatD = 0;
                }

                System.out.println("=== INFORME GENERAL ===");
                System.out.println("Grupos procesados: " + numGrupos);
                System.out.println("Registros validos: " + registrosValidos);
                System.out.println("Registros rechazados: " + registrosRechazados);
                System.out.println("Total entregas realizadas: " + sumaTotal + " paquetes");
                System.out.println("Promedio general: " + promedioTotal + " paquetes");
                System.out.println("Maximo global: " + maxTotal + " paquetes (Grupo " + grupoMax + ")");
                System.out.println("Minimo global: " + minTotal + " paquetes (Grupo " + grupoMin + ")");
                System.out.println("Total registros especiales: " + especialesTotal);
                System.out.println("Categoria A: " + catA + " (" + porcCatA + "%)");
                System.out.println("Categoria B: " + catB + " (" + porcCatB + "%)");
                System.out.println("Categoria C: " + catC + " (" + porcCatC + "%)");
                System.out.println("Categoria D: " + catD + " (" + porcCatD + "%)");
            }
        } while (opcionMenu != 3);
        leer.close();
    }
    
}
