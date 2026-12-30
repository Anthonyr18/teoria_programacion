import java.util.Scanner;

public class Ejer10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int cantParticipantes, puntuacion, i, j, validos, rechazados, totalProcesados;
        int mayor, menor, sumaParcial, sumaGeneral;
        float promedioParcial, promedioGeneral, indicadorEficiencia;
        String continuar, clasificacion, clasificacionFinal;
        
        do {
            validos = 0;
            rechazados = 0;
            sumaGeneral = 0;
            mayor = 0;
            menor = 0;
            
            System.out.println("Ingrese la cantidad de participantes a procesar:");
            cantParticipantes = sc.nextInt();
            
            while (cantParticipantes < 1) {
                System.out.println("Error: Debe ingresar al menos 1 participante. Intente nuevamente:");
                cantParticipantes = sc.nextInt();
            }
            
            // Ciclos anidados: Participantes y grupos de 15 registros
            for (i = 1; i <= cantParticipantes; i++) {
                sumaParcial = 0;
                System.out.println("\n--- PARTICIPANTE #" + i + " ---");
                
                for (j = 1; j <= 15; j++) {
                    System.out.println("Ingrese la puntuación del registro " + j + " (0 a 500 puntos):");
                    puntuacion = sc.nextInt();
                    
                    // Ciclo while para validar rango 0 a 500
                    while (puntuacion < 0 || puntuacion > 500) {
                        System.out.println("Error: Puntuación inválida (debe ser entre 0 y 500 puntos). Ingrese nuevamente:");
                        rechazados = rechazados + 1;
                        puntuacion = sc.nextInt();
                    }
                    
                    // Condición simple
                    if (puntuacion == 500) {
                        System.out.println("   [!] Aviso: Puntuación perfecta alcanzada (500 puntos).");
                    }
                    
                    // Condición doble
                    if (puntuacion >= 250) {
                        System.out.println("   -> Desempeño: Prueba aprobada (sobre el mínimo).");
                    } else {
                        System.out.println("   -> Desempeño: Prueba por mejorar.");
                    }
                    
                    // Condición múltiple con decisiones anidadas
                    if (puntuacion == 0) {
                        clasificacion = "Sin Puntuación";
                    } else {
                        if (puntuacion <= 150) {
                            clasificacion = "Desempeño Bajo";
                        } else {
                            if (puntuacion <= 350) {
                                clasificacion = "Desempeño Medio";
                            } else {
                                // Rango 351 a 500: Decisión anidada
                                if (puntuacion <= 425) {
                                    clasificacion = "Desempeño Alto - Nivel Competitivo";
                                } else {
                                    clasificacion = "Desempeño Alto - Nivel Élite";
                                }
                            }
                        }
                    }
                    
                    System.out.println("   -> Clasificación: " + clasificacion);
                    
                    validos = validos + 1;
                    sumaParcial = sumaParcial + puntuacion;
                    sumaGeneral = sumaGeneral + puntuacion;
                    
                    if (validos == 1) {
                        mayor = puntuacion;
                        menor = puntuacion;
                    } else {
                        if (puntuacion > mayor) {
                            mayor = puntuacion;
                        }
                        if (puntuacion < menor) {
                            menor = puntuacion;
                        }
                    }
                }
                
                // Resultados parciales e indicador de desempeño por participante
                promedioParcial = (float) sumaParcial / 15;
                indicadorEficiencia = (promedioParcial / 500) * 100;
                System.out.println(">> Resumen Participante #" + i + ": Puntos = " + sumaParcial 
                        + " | Promedio = " + promedioParcial + " | Indicador de desempeño = " + indicadorEficiencia + "%");
            }
            
            // Resultados generales e informe final
            totalProcesados = validos + rechazados;
            promedioGeneral = (float) sumaGeneral / validos;
            indicadorEficiencia = (promedioGeneral / 500) * 100;
            
            if (promedioGeneral <= 150) {
                clasificacionFinal = "Rendimiento Deportivo Bajo";
            } else {
                if (promedioGeneral <= 350) {
                    clasificacionFinal = "Rendimiento Deportivo Regular";
                } else {
                    clasificacionFinal = "Rendimiento Deportivo Sobresaliente";
                }
            }
            
            System.out.println("\n================ INFORME FINAL ================");
            System.out.println("Total procesado                 : " + totalProcesados);
            System.out.println("Cantidad de registros válidos   : " + validos);
            System.out.println("Cantidad de registros rechazados: " + rechazados);
            System.out.println("Promedio general de puntuación  : " + promedioGeneral);
            System.out.println("Indicador general de desempeño  : " + indicadorEficiencia + "%");
            System.out.println("Mayor valor registrado          : " + mayor);
            System.out.println("Menor valor registrado          : " + menor);
            System.out.println("Clasificación final             : " + clasificacionFinal);
            System.out.println("===============================================");
            
            System.out.println("¿Desea procesar otro grupo de participantes? (S/N):");
            continuar = sc.next();
            
        } while (!continuar.equalsIgnoreCase("N"));
        
        System.out.println("Sistema finalizado.");
        sc.close();
    }
}
