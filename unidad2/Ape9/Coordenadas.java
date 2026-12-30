import java.util.Scanner;

public class Coordenadas {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Transformador de coordenadas (x, y) a (r, angulo)");
        System.out.println("Escribe las coordenadas en formato (x, y) o 'salir' para terminar.");

        while (true) {
            System.out.print("\nEntrada: ");
            if (!scanner.hasNextLine()) {
                break;
            }

            String entrada = scanner.nextLine().trim();
            if (entrada.equalsIgnoreCase("salir")) {
                System.out.println("Programa finalizado.");
                break;
            }

            if (!entrada.startsWith("(") || !entrada.endsWith(")")) {
                System.out.println("Error de formato. Usa el formato (x, y).");
                continue;
            }

            String contenido = entrada.substring(1, entrada.length() - 1).trim();
            String[] partes = contenido.split(",");
            if (partes.length != 2) {
                System.out.println("Error de formato. Debes ingresar exactamente dos valores separados por coma.");
                continue;
            }

            float x;
            float y;
            try {
                x = Float.parseFloat(partes[0].trim().replace(',', '.'));
                y = Float.parseFloat(partes[1].trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Error de tipo. Asegúrate de ingresar números reales válidos.");
                continue;
            }

            if (!Float.isFinite(x) || !Float.isFinite(y)) {
                System.out.println("Error numérico. Los valores deben ser finitos.");
                continue;
            }

            float r = (float) Math.hypot(x, y);
            System.out.printf("Radio (r): %.4f%n", r);

            if (x == 0.0f && y == 0.0f) {
                System.out.println("Ángulo: indefinido en el origen (0, 0).");
            } else {
                float anguloGrados = (float) Math.toDegrees(Math.atan2(y, x));
                System.out.printf("Ángulo: %.4f°%n", anguloGrados);
            }
        }

        scanner.close();
    }
}