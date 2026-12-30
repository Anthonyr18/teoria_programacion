import java.util.Scanner;

public class Ejer5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int cantidadProductos, producto, registro = 0;
        int totalProcesado, cantidadRegistrosValidos, cantidadRegistrosRechazados = 0;
        int stock, stockAnterior = 0, sumaGeneral, mayorValor = 0, menorValor = 0;
        float sumaParcial, promedioParcial, promedio = 0.0f;
        int mayorParcial = 0, menorParcial = 0;
        String clasificacion, validacionSecuencia, clasificacionFinal, repetirOperacion;
        boolean primerValidoGeneral, primerValidoParcial;
        
        do {
            totalProcesado = 0;
            cantidadRegistrosValidos = 0;
            cantidadRegistrosRechazados = 0;
            sumaGeneral = 0;
            primerValidoGeneral = true;
            
            System.out.println("==================================================");
            System.out.println("   ADMINISTRACION DE EXISTENCIAS DE PRODUCTOS     ");
            System.out.println("==================================================");
            
            System.out.println("Ingrese la cantidad de productos a procesar:");
            cantidadProductos = sc.nextInt();
            while (cantidadProductos <= 0) {
                System.out.println("Error: La cantidad de productos debe ser mayor a 0. Ingrese nuevamente:");
                cantidadProductos = sc.nextInt();
            }
            
            for (producto = 1; producto <= cantidadProductos; producto++) {
                System.out.println();
                System.out.println("--- PRODUCTO #" + producto + " (Grupo de 8 registros) ---");
                
                sumaParcial = 0;
                primerValidoParcial = true;
                
                for (registro = 1; registro <= 8; registro++) {
                    System.out.println("Producto #" + producto + " - Registro #" + registro + " (Ingrese stock en unidades [0 - 1000]):");
                    stock = sc.nextInt();
                    
                    while (stock < 0 || stock > 1000) {
                        cantidadRegistrosRechazados = cantidadRegistrosRechazados + 1;
                        System.out.println("Registro invalido: el stock debe estar entre 0 y 1000 unidades.");
                        System.out.println("Ingrese nuevamente el stock para el Registro #" + registro + ":");
                        stock = sc.nextInt();
                    }
                    
                    cantidadRegistrosValidos = cantidadRegistrosValidos + 1;
                    sumaParcial = sumaParcial + stock;
                    sumaGeneral = sumaGeneral + stock;
                    
                    if (primerValidoParcial) {
                        mayorParcial = stock;
                        menorParcial = stock;
                        validacionSecuencia = "Inicio de secuencia";
                        primerValidoParcial = false;
                    } else {
                        if (stock > stockAnterior) {
                            validacionSecuencia = "Secuencia creciente";
                        } else {
                            if (stock < stockAnterior) {
                                validacionSecuencia = "Secuencia decreciente";
                            } else {
                                validacionSecuencia = "Secuencia constante";
                            }
                        }
                        
                        if (stock > mayorParcial) {
                            mayorParcial = stock;
                        }
                        if (stock < menorParcial) {
                            menorParcial = stock;
                        }
                    }
                    
                    stockAnterior = stock;
                    
                    if (primerValidoGeneral) {
                        mayorValor = stock;
                        menorValor = stock;
                        primerValidoGeneral = false;
                    } else {
                        if (stock > mayorValor) {
                            mayorValor = stock;
                        }
                        if (stock < menorValor) {
                            menorValor = stock;
                        }
                    }
                    
                    if (stock <= 200) {
                        if (stock == 0) {
                            clasificacion = "Sin existencias (0 unidades)";
                        } else {
                            clasificacion = "Existencias bajas (1 a 200 unidades)";
                        }
                    } else {
                        if (stock <= 700) {
                            if (stock <= 450) {
                                clasificacion = "Existencias moderadas (201 a 450 unidades)";
                            } else {
                                clasificacion = "Existencias optimas (451 a 700 unidades)";
                            }
                        } else {
                            if (stock <= 900) {
                                clasificacion = "Existencias altas (701 a 900 unidades)";
                            } else {
                                clasificacion = "Exceso de existencias (901 a 1000 unidades)";
                            }
                        }
                    }
                    
                    System.out.println("Validacion de secuencia: " + validacionSecuencia + " | Clasificacion: " + clasificacion);
                }
                
                promedioParcial = sumaParcial / 8;
                System.out.println();
                System.out.println("--- RESULTADOS PARCIALES PRODUCTO #" + producto + " ---");
                System.out.println("Total unidades del producto: " + sumaParcial + " unidades");
                System.out.println("Promedio del producto:       " + promedioParcial + " unidades");
                System.out.println("Mayor valor del producto:    " + mayorParcial + " unidades");
                System.out.println("Menor valor del producto:    " + menorParcial + " unidades");
                System.out.println("--------------------------------------------------");
            }
            
            totalProcesado = cantidadRegistrosValidos + cantidadRegistrosRechazados;
            promedio = (float) sumaGeneral / cantidadRegistrosValidos;
            
            if (promedio <= 200) {
                clasificacionFinal = "Existencias Criticas";
            } else {
                if (promedio <= 700) {
                    clasificacionFinal = "Existencias Normales";
                } else {
                    clasificacionFinal = "Existencias Elevadas";
                }
            }
            
            System.out.println();
            System.out.println("==================================================");
            System.out.println("                  INFORME FINAL                   ");
            System.out.println("==================================================");
            System.out.println("Total procesado:                  " + totalProcesado);
            System.out.println("Cantidad de registros validos:    " + cantidadRegistrosValidos);
            System.out.println("Cantidad de registros rechazados: " + cantidadRegistrosRechazados);
            System.out.println("Promedio:                         " + promedio + " unidades");
            System.out.println("Mayor valor:                      " + mayorValor + " unidades");
            System.out.println("Menor valor:                      " + menorValor + " unidades");
            System.out.println("Clasificacion final:              " + clasificacionFinal);
            System.out.println("==================================================");
            
            System.out.println();
            System.out.println("Desea repetir la operacion? (S/N):");
            repetirOperacion = sc.next();
            
        } while (!repetirOperacion.equalsIgnoreCase("N"));
        
        System.out.println("Operacion finalizada.");
        sc.close();
    }
}
