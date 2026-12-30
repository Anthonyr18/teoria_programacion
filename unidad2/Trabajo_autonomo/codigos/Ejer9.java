import java.util.Scanner;

public class Ejer9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int cantRepartidores, paquetesEntregados, i, j, validos, rechazados, totalProcesados;
        int mayor, menor, sumaPaquetesParcial, sumaPaquetesGeneral;
        float costoPorPaquete = 1.50f;
        float presupuestoParcial, presupuestoGeneral, promedioParcial, promedioGeneral;
        String continuar, clasificacion, clasificacionFinal;
        
        do {
            validos = 0;
            rechazados = 0;
            sumaPaquetesGeneral = 0;
            presupuestoGeneral = 0.0f;
            mayor = 0;
            menor = 0;
            
            System.out.println("Ingrese la cantidad de repartidores a procesar:");
            cantRepartidores = sc.nextInt();
            
            while (cantRepartidores < 1) {
                System.out.println("Error: Debe ingresar al menos 1 repartidor. Intente nuevamente:");
                cantRepartidores = sc.nextInt();
            }
            
            // Ciclos anidados: Repartidores y grupos de 15 registros
            for (i = 1; i <= cantRepartidores; i++) {
                sumaPaquetesParcial = 0;
                presupuestoParcial = 0.0f;
                System.out.println("\n--- REPARTIDOR #" + i + " ---");
                
                for (j = 1; j <= 15; j++) {
                    System.out.println("Ingrese cantidad de paquetes entregados del registro " + j + " (0 a 500 paquetes):");
                    paquetesEntregados = sc.nextInt();
                    
                    // Ciclo while para validar rango 0 a 500
                    while (paquetesEntregados < 0 || paquetesEntregados > 500) {
                        System.out.println("Error: Dato inválido (debe ser entre 0 y 500 paquetes). Ingrese nuevamente:");
                        rechazados = rechazados + 1;
                        paquetesEntregados = sc.nextInt();
                    }
                    
                    // Condición simple
                    if (paquetesEntregados == 500) {
                        System.out.println("   [!] Aviso: Capacidad máxima de entrega alcanzada (500 paquetes).");
                    }
                    
                    // Condición doble
                    if (paquetesEntregados >= 250) {
                        System.out.println("   -> Cumplimiento: Meta diaria superada.");
                    } else {
                        System.out.println("   -> Cumplimiento: Entrega estándar / debajo de meta.");
                    }
                    
                    // Condición múltiple con decisiones anidadas
                    if (paquetesEntregados == 0) {
                        clasificacion = "Sin Entregas Registradas";
                    } else {
                        if (paquetesEntregados <= 150) {
                            clasificacion = "Cumplimiento Bajo";
                        } else {
                            if (paquetesEntregados <= 350) {
                                clasificacion = "Cumplimiento Medio";
                            } else {
                                // Rango 351 a 500: Decisión anidada
                                if (paquetesEntregados <= 425) {
                                    clasificacion = "Cumplimiento Alto - Bono Estándar";
                                } else {
                                    clasificacion = "Cumplimiento Alto - Bono Especial y Auditoría";
                                }
                            }
                        }
                    }
                    
                    System.out.println("   -> Clasificación: " + clasificacion);
                    
                    validos = validos + 1;
                    sumaPaquetesParcial = sumaPaquetesParcial + paquetesEntregados;
                    sumaPaquetesGeneral = sumaPaquetesGeneral + paquetesEntregados;
                    
                    if (validos == 1) {
                        mayor = paquetesEntregados;
                        menor = paquetesEntregados;
                    } else {
                        if (paquetesEntregados > mayor) {
                            mayor = paquetesEntregados;
                        }
                        if (paquetesEntregados < menor) {
                            menor = paquetesEntregados;
                        }
                    }
                }
                
                // Resultados parciales por repartidor y control de presupuesto parcial
                promedioParcial = (float) sumaPaquetesParcial / 15;
                presupuestoParcial = sumaPaquetesParcial * costoPorPaquete;
                System.out.println(">> Resumen Repartidor #" + i + ": Total paquetes = " + sumaPaquetesParcial 
                        + " | Promedio = " + promedioParcial + " | Presupuesto = $" + presupuestoParcial);
            }
            
            // Cálculos generales e informe final
            totalProcesados = validos + rechazados;
            promedioGeneral = (float) sumaPaquetesGeneral / validos;
            presupuestoGeneral = sumaPaquetesGeneral * costoPorPaquete;
            
            if (promedioGeneral <= 150) {
                clasificacionFinal = "Rendimiento General Bajo";
            } else {
                if (promedioGeneral <= 350) {
                    clasificacionFinal = "Rendimiento General Óptimo";
                } else {
                    clasificacionFinal = "Rendimiento General Sobresaliente";
                }
            }
            
            System.out.println("\n================ INFORME FINAL ================");
            System.out.println("Total procesado                 : " + totalProcesados);
            System.out.println("Cantidad de registros válidos   : " + validos);
            System.out.println("Cantidad de registros rechazados: " + rechazados);
            System.out.println("Total general de paquetes       : " + sumaPaquetesGeneral);
            System.out.println("Presupuesto total requerido     : $" + presupuestoGeneral);
            System.out.println("Promedio general de entregas    : " + promedioGeneral);
            System.out.println("Mayor valor registrado          : " + mayor);
            System.out.println("Menor valor registrado          : " + menor);
            System.out.println("Clasificación final             : " + clasificacionFinal);
            System.out.println("===============================================");
            
            System.out.println("¿Desea procesar otro grupo de repartidores? (S/N):");
            continuar = sc.next();
            
        } while (!continuar.equalsIgnoreCase("N"));
        
        System.out.println("Sistema finalizado.");
        sc.close();
    }
}
