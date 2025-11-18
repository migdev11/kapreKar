public class Kaprekar {

    public void procesar(int numero, int opcionMetodo) {
        final int CONSTANTE = 6174;

        // Validación inicial
        if (numero < 0 || numero > 9999) {
            System.out.println("Error: El número debe ser entre 0 y 9999.");
            return;
        }

        int actual = numero;
        int pasos = 0;
        String nombreMetodo = "";

        // Definir nombre para imprimir
        switch(opcionMetodo) {
            case 1: nombreMetodo = "Bubble Sort"; break;
            case 2: nombreMetodo = "Selection Sort"; break;
            case 3: nombreMetodo = "Insertion Sort"; break;
        }

        System.out.println("\n--- Procesando " + numero + " con " + nombreMetodo + " ---");
        System.out.printf("| %-4s | %-6s | %-6s | %-9s |\n", "Paso", "Mayor", "Menor", "Resultado");
        System.out.println("-----------------------------------------------------");

        while (actual != CONSTANTE) {
            // 1. Usamos la utilidad para obtener digitos (ej. 0045)
            char[] digitos = SortingUtils.obtenerArregloDigitos(actual);

            // 2. Validar si son iguales (ej. 1111)
            if (SortingUtils.tieneDigitosIguales(digitos)) {
                System.out.println("|  --  |  ----  |  ----  |    0000   |");
                System.out.println("⚠️ Dígitos idénticos. El proceso termina.");
                return;
            }

            // 3. LLAMAR AL ALGORITMO ELEGIDO (Aquí conectamos los archivos)
            switch (opcionMetodo) {
                case 1: BubbleSort.ordenar(digitos); break;
                case 2: SelectionSort.ordenar(digitos); break;
                case 3: InsertionSort.ordenar(digitos); break;
                default: BubbleSort.ordenar(digitos); break;
            }

            // 4. Matemática de Kaprekar
            String menorStr = new String(digitos); // Ya ordenado ascendente
            String mayorStr = new StringBuilder(menorStr).reverse().toString(); // Invertir para descendente

            int menor = Integer.parseInt(menorStr);
            int mayor = Integer.parseInt(mayorStr);
            int resultado = mayor - menor;

            pasos++;

            // Imprimir fila
            System.out.printf("| %-4d |  %04d  |  %04d  |   %04d    |\n", pasos, mayor, menor, resultado);

            actual = resultado;
            if (actual == 0) break;
            if (pasos > 50) break; // Seguridad
        }

        if (actual == CONSTANTE) {
            System.out.println("-----------------------------------------------------");
            System.out.println("¡ÉXITO! Constante 6174 alcanzada en " + pasos + " pasos.");
        }
    }
}
