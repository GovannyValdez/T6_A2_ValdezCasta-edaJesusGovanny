
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class BusquedasComparativas {
	
	 public static void busquedaBinaria(int[] arr, int target) {
	        int comparaciones = 0;
	        int pasos = 0;
	        long t0 = System.nanoTime();

	        int lo = 0, hi = arr.length - 1;
	        int pos = -1;
	        while (lo <= hi) {
	            pasos++;
	            int mid = lo + (hi - lo) / 2;
	            comparaciones++;
	            if (arr[mid] == target) {
	                pos = mid;
	                break;
	            } else if (arr[mid] < target) {
	                lo = mid + 1;
	            } else {
	                hi = mid - 1;
	            }
	        }

	        long t1 = System.nanoTime();
	        System.out.println("=== Búsqueda Binaria ===");
	        if (pos >= 0) System.out.println("Encontrado en índice " + pos);
	        else System.out.println("No encontrado");
	        System.out.println("Pasadas (iteraciones): " + pasos);
	        System.out.println("Comparaciones: " + comparaciones);
	        System.out.println("Tiempo (ns): " + (t1 - t0));
	    }

	    public static void busquedaInterpolacion(int[] arr, int target) {
	        int comparaciones = 0;
	        int pasos = 0;
	        long t0 = System.nanoTime();

	        int lo = 0, hi = arr.length - 1;
	        int pos = -1;
	        while (lo <= hi && target >= arr[lo] && target <= arr[hi]) {
	            pasos++;
	            if (arr[hi] == arr[lo]) break;
	            int probe = lo + ( (target - arr[lo]) * (hi - lo) / (arr[hi] - arr[lo]) );
	            comparaciones++;
	            if (arr[probe] == target) {
	                pos = probe;
	                break;
	            }
	            if (arr[probe] < target) {
	                lo = probe + 1;
	            } else {
	                hi = probe - 1;
	            }
	        }

	        long t1 = System.nanoTime();
	        System.out.println("=== Búsqueda por Interpolación ===");
	        if (pos >= 0) System.out.println("Encontrado en índice " + pos);
	        else System.out.println("No encontrado");
	        System.out.println("Pasadas (iteraciones): " + pasos);
	        System.out.println("Comparaciones: " + comparaciones);
	        System.out.println("Tiempo (ns): " + (t1 - t0));
	    }

	    public static void busquedaHash(Integer[] table, int tableSize, int target) {
	        int comparaciones = 0;
	        int pasos = 0;
	        long t0 = System.nanoTime();

	        int h = target % tableSize;
	        int inicial = h;
	        boolean encontrado = false;
	        while (table[h] != null) {
	            pasos++;
	            comparaciones++;
	            if (table[h] == target) {
	                encontrado = true;
	                break;
	            }
	            h = (h + 1) % tableSize;
	            if (h == inicial) break; 
	        }

	        long t1 = System.nanoTime();
	        System.out.println("=== Búsqueda por Hash (sondeo lineal) ===");
	        if (encontrado) System.out.println("Encontrado en posición hash " + h);
	        else System.out.println("No encontrado");
	        System.out.println("Pasadas (intentos de acceso): " + pasos);
	        System.out.println("Comparaciones: " + comparaciones);
	        System.out.println("Tiempo (ns): " + (t1 - t0));
	    }
	
	
	
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int N = 100;
        int[] arr = new int[N];
        Random rnd = new Random();

        
        for (int i = 0; i < N; i++) {
            arr[i] = rnd.nextInt(101); 
        }

        
        Arrays.sort(arr);

        
        int tableSize = 200; 
        Integer[] hashTable = new Integer[tableSize];
        for (int x : arr) {
            int h = x % tableSize;
            
            while (hashTable[h] != null) {
                h = (h + 1) % tableSize;
            }
            hashTable[h] = x;
        }

        System.out.println("Vector generado y tabla hash creada.");
        System.out.print("Introduce el número a buscar (0-100): ");
        int target = scanner.nextInt();

        System.out.println("Elige método de búsqueda:");
        System.out.println("1. Búsqueda Binaria");
        System.out.println("2. Búsqueda por Interpolación");
        System.out.println("3. Búsqueda por Hash");
        int opcion = scanner.nextInt();

        switch (opcion) {
            case 1:
                busquedaBinaria(arr, target);
                break;
            case 2:
                busquedaInterpolacion(arr, target);
                break;
            case 3:
                busquedaHash(hashTable, tableSize, target);
                break;
            default:
                System.out.println("Opción no válida");
        }
        scanner.close();
    }

   
}
