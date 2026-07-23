import java.util.Random;
import java.util.Scanner;

public class Main {
    
    public static int obtenerMayor(int[] arreglo) {
        int mayor = arreglo[0];
        for (int i = 1; i < arreglo.length; i++) {
            if (arreglo[i] > mayor) {
                mayor = arreglo[i];
            }
        }
        return mayor;
    }

    public static int obtenerMenor(int[] arreglo) {
        int menor = arreglo[0];
        for (int i = 1; i < arreglo.length; i++) {
            if (arreglo[i] < menor) {
                menor = arreglo[i];
            }
        }
        return menor;
    }

    public static void ordenarArreglo(int[] arreglo) {
        for (int i = 0; i < arreglo.length - 1; i++) {
            for (int j = 0; j < arreglo.length - 1 - i; j++) {
                if (arreglo[j] > arreglo[j + 1]) {
                    int aux = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = aux;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Ingrese el tamaño del arreglo: ");
        int n = sc.nextInt();

        int[] arreglo = new int[n];

        System.out.println("\n¿Cómo desea llenar el arreglo?");
        System.out.println("1. Ingresar valores manualmente");
        System.out.println("2. Generar valores aleatorios");
        System.out.print("Opción: ");
        int opcion = sc.nextInt();

        if (opcion == 1) {
            for (int i = 0; i < n; i++) {
                System.out.print("Ingrese el valor [" + i + "]: ");
                arreglo[i] = sc.nextInt();
            }
        } else {
            System.out.println("\nValores generados aleatoriamente:");
            for (int i = 0; i < n; i++) {
                arreglo[i] = random.nextInt(100) + 1;
                System.out.print(arreglo[i] + " ");
            }
            System.out.println();
        }

        System.out.println("\nArreglo original:");
        for (int valor : arreglo) {
            System.out.print(valor + " ");
        }

        System.out.println("\n\nValor mayor: " + obtenerMayor(arreglo));
        System.out.println("Valor menor: " + obtenerMenor(arreglo));

        ordenarArreglo(arreglo);

        System.out.println("\nArreglo ordenado:");
        for (int valor : arreglo) {
            System.out.print(valor + " ");
        }

        sc.close();
    }
}