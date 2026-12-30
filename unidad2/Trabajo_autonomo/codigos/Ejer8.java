import java.util.Scanner;

public class Ejer8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int cantLectores, librosPrestados, i, j, validos, rechazados, totalProcesados;
        int mayor, menor, sumaLibrosParcial, sumaLibrosGeneral;
        float costoPorLibro = 2.50f;
        float presupuestoParcial, presupuestoGeneral, promedioParcial, promedioGeneral;
        String continuar, clasificacion, clasificacionFinal;
        
        do {
            validos = 0;
            rechazados = 0;
            sumaLibrosGeneral = 0;
            presupuestoGeneral = 0.0f;
            mayor = 0;
            menor = 0;
            
            System.out.println("Ingrese la cantidad de lectores a procesar:");
            cantLectores = sc.nextInt();
            
            while (cantLectores < 1) {
                System.out.println("Error: Debe ingresar al menos 1 lector. Intente nuevamente:");
                cantLectores = sc.nextInt();
            }
            
            // Ciclos anidados: Lectores y grupos de 15 registros
            for (i = 1; i <= cantLectores; i++) {
                sumaLibrosParcial = 0;
                presupuestoParcial = 0.0f;
                System.out.println("\n--- LECTOR #" + i + " ---");
                
                for (j = 1; j <= 15; j++) {
                    System.out.println("Ingrese cantidad de libros prestados del registro " + j + " (0 a 30 libros):");
                    librosPrestados = sc.nextInt();
                    
                    // Ciclo while para validar rango 0 a 30
                    while (librosPrestados < 0 || librosPrestados > 30) {
                        System.out.println("Error: Dato inválido (debe ser entre 0 y 30 libros). Ingrese nuevamente:");
                        rechazados = rechazados + 1;
                        librosPrestados = sc.nextInt();
                    }
                    
                    // Condición simple
                    if (librosPrestados == 30) {
                        System.out.println("   [!] Aviso: Límite máximo de préstamo alcanzado (30 libros).");
                    }
                    
                    // Condición doble
                    if (librosPrestados >= 15) {
                        System.out.println("   -> Préstamo de alta demanda.");
                    } else {
                        System.out.println("   -> Préstamo regular.");
                    }
                    
                    // Condición múltiple con decisiones anidadas
                    if (librosPrestados == 0) {
                        clasificacion = "Sin Movimiento";
                    } else {
                        if (librosPrestados <= 10) {
                            clasificacion = "Demanda Baja";
                        } else {
                            if (librosPrestados <= 20) {
                                clasificacion = "Demanda Media";
                            } else {
                                // Rango 21 a 30: Decisión anidada
                                if (librosPrestados <= 25) {
                                    clasificacion = "Demanda Alta - Revisión Estándar";
                                } else {
                                    clasificacion = "Demanda Alta - Control Presupuestario Especial";
                                }
                            }
                        }
                    }
                    
                    System.out.println("   -> Clasificación: " + clasificacion);
                    
                    validos = validos + 1;
                    sumaLibrosParcial = sumaLibrosParcial + librosPrestados;
                    sumaLibrosGeneral = sumaLibrosGeneral + librosPrestados;
                    
                    if (validos == 1) {
                        mayor = librosPrestados;
                        menor = librosPrestados;
                    } else {
                        if (librosPrestados > mayor) {
                            mayor = librosPrestados;
                        }
                        if (librosPrestados < menor) {
                            menor = librosPrestados;
                        }
                    }
                }
                
                // Resultados parciales por lector y control de presupuesto parcial
                promedioParcial = (float) sumaLibrosParcial / 15;
                presupuestoParcial = sumaLibrosParcial * costoPorLibro;
                System.out.println(">> Resumen Lector #" + i + ": Total libros = " + sumaLibrosParcial 
                        + " | Promedio = " + promedioParcial + " | Presupuesto = $" + presupuestoParcial);
            }
            
            // Cálculos generales e informe final
            totalProcesados = validos + rechazados;
            promedioGeneral = (float) sumaLibrosGeneral / validos;
            presupuestoGeneral = sumaLibrosGeneral * costoPorLibro;
            
            if (promedioGeneral <= 10) {
                clasificacionFinal = "Uso Bibliotecario Bajo";
            } else {
                if (promedioGeneral <= 20) {
                    clasificacionFinal = "Uso Bibliotecario Moderado";
                } else {
                    clasificacionFinal = "Uso Bibliotecario Intensivo";
                }
            }
            
            System.out.println("\n================ INFORME FINAL ================");
            System.out.println("Total procesado                 : " + totalProcesados);
            System.out.println("Cantidad de registros válidos   : " + validos);
            System.out.println("Cantidad de registros rechazados: " + rechazados);
            System.out.println("Total general de libros         : " + sumaLibrosGeneral);
            System.out.println("Presupuesto total requerido     : $" + presupuestoGeneral);
            System.out.println("Promedio general de préstamos   : " + promedioGeneral);
            System.out.println("Mayor valor registrado          : " + mayor);
            System.out.println("Menor valor registrado          : " + menor);
            System.out.println("Clasificación final             : " + clasificacionFinal);
            System.out.println("===============================================");
            
            System.out.println("¿Desea procesar otro grupo de lectores? (S/N):");
            continuar = sc.next();
            
        } while (!continuar.equalsIgnoreCase("N"));
        
        System.out.println("Sistema finalizado.");
        sc.close();
    }
}
