public class SortingUtils {

    // Verifica si todos los dígitos son iguales (ej: 1111, 2222)
    public static boolean tieneDigitosIguales(char[] arr) {
        char primero = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != primero) return false;
        }
        return true;
    }

    // Convierte el número a un arreglo de caracteres rellenando con ceros (ej: 7 -> 0007)
    public static char[] obtenerArregloDigitos(int numero) {
        String numeroStr = String.format("%04d", numero);
        return numeroStr.toCharArray();
    }
}
