import java.util.Scanner;

public class Ejer4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int cantMedidores, m, r, totalValidos, totalRechazados, totalProcesados;
        float consumo, sumaGeneral, promedioGeneral, mayorGeneral = 0, menorGeneral = 0;
        float sumaParcial, promedioParcial, mayorParcial = 0, menorParcial = 0;
        String clasificacionRegistro, clasificacionFinal, repetirSistema;
        boolean esPrimerValidoGeneral, esPrimerValidoParcial;
        
        do {
            totalValidos = 0;
            totalRechazados = 0;
            sumaGeneral = 0;
            esPrimerValidoGeneral = true;
            
            System.out.println("==================================================");
            System.out.println("   SISTEMA DE ADMINISTRACION DE CONSUMO ELECTRICO ");
            System.out.println("==================================================");
            
            System.out.println("Ingrese la cantidad de medidores a procesar:");
            cantMedidores = sc.nextInt();
            while (cantMedidores <= 0) {
                System.out.println("Error: La cantidad de medidores debe ser mayor a 0. Intente nuevamente:");
                cantMedidores = sc.nextInt();
            }
            
            for (m = 1; m <= cantMedidores; m++) {
                System.out.println();
                System.out.println("--- PROCESANDO MEDIDOR #" + m + " (Grupo de 5 registros) ---");
                
                sumaParcial = 0;
                esPrimerValidoParcial = true;
                
                for (r = 1; r <= 5; r++) {
                    System.out.println("Medidor #" + m + " - Registro #" + r + " (Ingrese consumo en kWh [1 - 1000]):");
                    consumo = sc.nextFloat();
                    
                    while (consumo < 1 || consumo > 1000) {
                        totalRechazados = totalRechazados + 1;
                        System.out.println("  [!] Registro invalido (fuera de rango 1-1000). Rechazado.");
                        System.out.println("  Ingrese nuevamente el consumo para el Registro #" + r + ":");
                        consumo = sc.nextFloat();
                    }
                    
                    totalValidos = totalValidos + 1;
                    sumaParcial = sumaParcial + consumo;
                    sumaGeneral = sumaGeneral + consumo;
                    
                    if (esPrimerValidoParcial) {
                        mayorParcial = consumo;
                        menorParcial = consumo;
                        esPrimerValidoParcial = false;
                    } else {
                        if (consumo > mayorParcial) {
                            mayorParcial = consumo;
                        }
                        if (consumo < menorParcial) {
                            menorParcial = consumo;
                        }
                    }
                    
                    if (esPrimerValidoGeneral) {
                        mayorGeneral = consumo;
                        menorGeneral = consumo;
                        esPrimerValidoGeneral = false;
                    } else {
                        if (consumo > mayorGeneral) {
                            mayorGeneral = consumo;
                        }
                        if (consumo < menorGeneral) {
                            menorGeneral = consumo;
                        }
                    }
                    
                    if (consumo <= 300) {
                        if (consumo <= 100) {
                            clasificacionRegistro = "Consumo Minimo (Subsidio Especial)";
                        } else {
                            clasificacionRegistro = "Consumo Residencial Bajo";
                        }
                    } else {
                        if (consumo <= 700) {
                            if (consumo <= 500) {
                                clasificacionRegistro = "Consumo Moderado Estandar";
                            } else {
                                clasificacionRegistro = "Consumo Moderado Alto";
                            }
                        } else {
                            if (consumo <= 900) {
                                clasificacionRegistro = "Consumo Elevado (Alerta Preventiva)";
                            } else {
                                clasificacionRegistro = "Consumo Critico (Sobrecarga)";
                            }
                        }
                    }
                    
                    System.out.println("  -> Registro aceptado. Clasificacion: " + clasificacionRegistro);
                }
                
                promedioParcial = sumaParcial / 5;
                System.out.println();
                System.out.println(">>> REPORTE PARCIAL MEDIDOR #" + m + " <<<");
                System.out.println("Subtotal kWh del medidor: " + sumaParcial + " kWh");
                System.out.println("Promedio del medidor: " + promedioParcial + " kWh");
                System.out.println("Mayor consumo del medidor: " + mayorParcial + " kWh");
                System.out.println("Menor consumo del medidor: " + menorParcial + " kWh");
                System.out.println("--------------------------------------------------");
            }
            
            totalProcesados = totalValidos + totalRechazados;
            promedioGeneral = sumaGeneral / totalValidos;
            
            if (promedioGeneral <= 300) {
                clasificacionFinal = "EFICIENTE (Consumo global bajo)";
            } else {
                if (promedioGeneral <= 700) {
                    clasificacionFinal = "NORMAL (Consumo global equilibrado)";
                } else {
                    clasificacionFinal = "CRITICO (Consumo global excesivo - Requiere auditoria)";
                }
            }
            
            System.out.println();
            System.out.println("---------------------------------------------------");
            System.out.println("            INFORME GENERAL DE CONSUMO            ");
            System.out.println("Total de intentos procesados:  " + totalProcesados);
            System.out.println("Cantidad de registros validos: " + totalValidos);
            System.out.println("Cantidad de registros rechazados: " + totalRechazados);
            System.out.println("Consumo total acumulado:       " + sumaGeneral + " kWh");
            System.out.println("Promedio general de consumo:   " + promedioGeneral + " kWh");
            System.out.println("Mayor valor registrado:        " + mayorGeneral + " kWh");
            System.out.println("Menor valor registrado:        " + menorGeneral + " kWh");
            System.out.println("Clasificacion final:           " + clasificacionFinal);
            System.out.println("==================================================");
            
            System.out.println();
            System.out.println("Desea realizar un nuevo procesamiento de medidores? (S/N):");
            repetirSistema = sc.next();
            
        } while (!repetirSistema.equalsIgnoreCase("N"));
        
        System.out.println("Sistema finalizado correctamente.");
        sc.close();
    }
}
