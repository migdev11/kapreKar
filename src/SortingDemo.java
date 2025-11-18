import java.util.Scanner;
import java.util.Random;

public class SortingDemo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Kaprekar kaprekarEngine = new Kaprekar();

        Random random = new Random();

        System.out.println("=== KAPREKAR: EJECUCIÓN ÚNICA ALEATORIA ===");

        try {
            // 1. Seleccionar el método
            System.out.println("\nSelecciona el método de ordenamiento:");
            System.out.println("1. Bubble Sort");
            System.out.println("2. Selection Sort");
            System.out.println("3. Insertion Sort");
            System.out.print(">> Opción: ");

            int opcion = scanner.nextInt();

            if (opcion < 1 || opcion > 3) {
                System.out.println("Opción no válida. Usando Bubble Sort.");
                opcion = 1;
            }

            // 2. Generar UN solo número de 4 dígitos (1000 - 9999)
            int numeroAleatorio = 1000 + random.nextInt(9000);

            System.out.println("\n============================================");
            System.out.println(" NÚMERO GENERADO AL AZAR: " + numeroAleatorio);
            System.out.println("============================================");

            // 3. Ejecutar la lógica una sola vez
            kaprekarEngine.procesar(numeroAleatorio, opcion);

        } catch (Exception e) {
            System.out.println("Error: Ingresa solo números enteros.");
        } finally {
            scanner.close();
        }

        System.out.println("\n>>> Fin del programa.");
    }
}