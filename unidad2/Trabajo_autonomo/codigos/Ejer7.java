import java.util.Scanner;

public class Ejer7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int cantFacturas, i, j, validos, rechazados, totalProcesados;
        float importe, impuesto, sumaParcial, sumaImpuestosParcial, sumaGeneral, sumaImpuestosGeneral;
        float mayor, menor, promedioParcial, promedioGeneral;
        String continuar, clasificacion, clasificacionFinal;
        
        do {
            validos = 0;
            rechazados = 0;
            sumaGeneral = 0.0f;
            sumaImpuestosGeneral = 0.0f;
            mayor = 0.0f;
            menor = 0.0f;
            
            System.out.println("Ingrese la cantidad de facturas a procesar:");
            cantFacturas = sc.nextInt();
            
            while (cantFacturas < 1) {
                System.out.println("Error: Debe ingresar al menos 1 factura. Intente nuevamente:");
                cantFacturas = sc.nextInt();
            }
            
            for (i = 1; i <= cantFacturas; i++) {
                sumaParcial = 0.0f;
                sumaImpuestosParcial = 0.0f;
                System.out.println("\n--- FACTURA #" + i + " ---");
                
                for (j = 1; j <= 12; j++) {
                    System.out.println("Ingrese el importe del registro " + j + " (1 a 10000 USD):");
                    importe = sc.nextFloat();
                    
                    while (importe < 1 || importe > 10000) {
                        System.out.println("Error: Importe fuera de rango (1 a 10000). Ingrese nuevamente:");
                        rechazados = rechazados + 1;
                        importe = sc.nextFloat();
                    }
                    
                    impuesto = importe * 0.15f;
                    
                    // Condición simple
                    if (importe == 10000) {
                        System.out.println("   [!] Aviso: Importe máximo permitido.");
                    }
                    
                    // Condición doble
                    if (importe >= 1000) {
                        System.out.println("   -> Operación de monto elevado.");
                    } else {
                        System.out.println("   -> Operación estándar.");
                    }
                    
                    // Condición múltiple con decisiones anidadas
                    if (importe <= 500) {
                        clasificacion = "Importe Bajo";
                    } else {
                        if (importe <= 3000) {
                            clasificacion = "Importe Medio";
                        } else {
                            if (importe <= 7000) {
                                clasificacion = "Importe Alto - Revisión Normal";
                            } else {
                                clasificacion = "Importe Alto - Auditoría Especial";
                            }
                        }
                    }
                    
                    System.out.println("   -> Impuesto: $" + impuesto + " | Clasificación: " + clasificacion);
                    
                    validos = validos + 1;
                    sumaParcial = sumaParcial + importe;
                    sumaImpuestosParcial = sumaImpuestosParcial + impuesto;
                    sumaGeneral = sumaGeneral + importe;
                    sumaImpuestosGeneral = sumaImpuestosGeneral + impuesto;
                    
                    if (validos == 1) {
                        mayor = importe;
                        menor = importe;
                    } else {
                        if (importe > mayor) {
                            mayor = importe;
                        }
                        if (importe < menor) {
                            menor = importe;
                        }
                    }
                }
                
                promedioParcial = sumaParcial / 12;
                System.out.println(">> Resumen Factura #" + i + ":");
                System.out.println("   Subtotal importes: $" + sumaParcial + " | Impuestos: $" + sumaImpuestosParcial + " | Promedio: $" + promedioParcial);
            }
            
            totalProcesados = validos + rechazados;
            promedioGeneral = sumaGeneral / validos;
            
            if (promedioGeneral <= 1000) {
                clasificacionFinal = "Operación General Baja";
            } else {
                if (promedioGeneral <= 5000) {
                    clasificacionFinal = "Operación General Moderada";
                } else {
                    clasificacionFinal = "Operación General Alta";
                }
            }
            
            System.out.println("\n================ INFORME FINAL ================");
            System.out.println("Total de registros procesados : " + totalProcesados);
            System.out.println("Cantidad de registros válidos : " + validos);
            System.out.println("Cantidad de registros rechazados: " + rechazados);
            System.out.println("Suma total de importes        : $" + sumaGeneral);
            System.out.println("Suma total de impuestos       : $" + sumaImpuestosGeneral);
            System.out.println("Promedio general de importes  : $" + promedioGeneral);
            System.out.println("Mayor valor registrado        : $" + mayor);
            System.out.println("Menor valor registrado        : $" + menor);
            System.out.println("Clasificación final           : " + clasificacionFinal);
            System.out.println("===============================================");
            
            System.out.println("¿Desea procesar otro grupo de facturas? (S/N):");
            continuar = sc.next();
            
        } while (!continuar.equalsIgnoreCase("N"));
        
        System.out.println("Programa finalizado.");
        sc.close();
    }
}
