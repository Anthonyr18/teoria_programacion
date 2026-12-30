import java.util.Scanner;

public class Ejer6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int conductores = 0, c = 0, r = 0, totalProcesado = 0, registrosValidos = 0, registrosRechazados = 0;
        float distanciaRecorrida = 0.0f, acumuladoParcial = 0.0f, acumuladoGeneral = 0.0f, promedioParcial = 0.0f, promedio = 0.0f;
        float mayorParcial = 0.0f, menorParcial = 0.0f, mayorValor = 0.0f, menorValor = 0.0f;
        String clasificacion = "", clasificacionFinal = "", repetirOperacion = "";
        
        do {
            registrosValidos = 0;
            registrosRechazados = 0;
            acumuladoGeneral = 0.0f;
            
            System.out.println("Ingrese cantidad de conductores:");
            conductores = sc.nextInt();
            while (conductores <= 0) {
                System.out.println("Invalido. Ingrese cantidad de conductores:");
                conductores = sc.nextInt();
            }
            
            for (c = 1; c <= conductores; c++) {
                acumuladoParcial = 0.0f;
                
                for (r = 1; r <= 12; r++) {
                    System.out.println("Conductor " + c + " - Registro " + r + " (distancia recorrida en kilometros [1-500]):");
                    distanciaRecorrida = sc.nextFloat();
                    
                    while (distanciaRecorrida < 1 || distanciaRecorrida > 500) {
                        registrosRechazados++;
                        System.out.println("Invalido. Ingrese distancia recorrida (1-500):");
                        distanciaRecorrida = sc.nextFloat();
                    }
                    
                    registrosValidos++;
                    acumuladoParcial += distanciaRecorrida;
                    acumuladoGeneral += distanciaRecorrida;
                    
                    if (r == 1) {
                        mayorParcial = distanciaRecorrida;
                        menorParcial = distanciaRecorrida;
                    } else {
                        if (distanciaRecorrida > mayorParcial) mayorParcial = distanciaRecorrida;
                        if (distanciaRecorrida < menorParcial) menorParcial = distanciaRecorrida;
                    }
                    
                    if (registrosValidos == 1) {
                        mayorValor = distanciaRecorrida;
                        menorValor = distanciaRecorrida;
                    } else {
                        if (distanciaRecorrida > mayorValor) mayorValor = distanciaRecorrida;
                        if (distanciaRecorrida < menorValor) menorValor = distanciaRecorrida;
                    }
                    
                    if (distanciaRecorrida <= 150) {
                        if (distanciaRecorrida <= 50) {
                            clasificacion = "Corta";
                        } else {
                            clasificacion = "Urbana";
                        }
                    } else {
                        if (distanciaRecorrida <= 350) {
                            clasificacion = "Media";
                        } else {
                            clasificacion = "Larga";
                        }
                    }
                    
                    System.out.println("Clasificacion: " + clasificacion + " | Acumulado: " + acumuladoParcial + " kilometros");
                }
                
                promedioParcial = acumuladoParcial / 12;
                System.out.println("Parcial Conductor " + c + " -> Acumulado: " + acumuladoParcial + " | Promedio: " + promedioParcial + " | Mayor: " + mayorParcial + " | Menor: " + menorParcial);
            }
            
            totalProcesado = registrosValidos + registrosRechazados;
            promedio = acumuladoGeneral / registrosValidos;
            
            if (promedio <= 150) {
                clasificacionFinal = "Corto";
            } else if (promedio <= 350) {
                clasificacionFinal = "Medio";
            } else {
                clasificacionFinal = "Largo";
            }
            
            System.out.println("--- INFORME ---");
            System.out.println("Total procesado: " + totalProcesado);
            System.out.println("Cantidad de registros validos: " + registrosValidos);
            System.out.println("Cantidad de registros rechazados: " + registrosRechazados);
            System.out.println("Promedio: " + promedio + " kilometros");
            System.out.println("Mayor valor: " + mayorValor + " kilometros");
            System.out.println("Menor valor: " + menorValor + " kilometros");
            System.out.println("Clasificacion final: " + clasificacionFinal);
            
            System.out.println("Repetir? (S/N):");
            repetirOperacion = sc.next();
        } while (!repetirOperacion.equalsIgnoreCase("N"));
        
        sc.close();
    }
}
