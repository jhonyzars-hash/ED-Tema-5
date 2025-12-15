package com.jhonysiystem.metodosordenamiento.funciones;

public class Ordenamientos {

    public static int[] burbuja(int[] arr) {
        int[] a = UtilArreglos.copiar(arr);

        for (int i = 0; i < a.length - 1; i++) {
            for (int j = 0; j < a.length - 1 - i; j++) {
                if (a[j] > a[j + 1]) {
                    int aux = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = aux;
                }
            }
        }
        return a;
    }

    public static int[] seleccion(int[] arr) {
        int[] a = UtilArreglos.copiar(arr);

        for (int i = 0; i < a.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < a[min]) {
                    min = j;
                }
            }
            int aux = a[i];
            a[i] = a[min];
            a[min] = aux;
        }
        return a;
    }

    public static int[] insercion(int[] arr) {
        int[] a = UtilArreglos.copiar(arr);

        for (int i = 1; i < a.length; i++) {
            int key = a[i];
            int j = i - 1;

            while (j >= 0 && a[j] > key) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
        return a;
    }

    public static int[] mergeSort(int[] arr) {
        int[] a = UtilArreglos.copiar(arr);
        mergeSortRec(a, 0, a.length - 1);
        return a;
    }

    private static void mergeSortRec(int[] a, int inicio, int fin) {
        if (inicio >= fin) return;

        int medio = (inicio + fin) / 2;
        mergeSortRec(a, inicio, medio);
        mergeSortRec(a, medio + 1, fin);
        merge(a, inicio, medio, fin);
    }

    private static void merge(int[] a, int inicio, int medio, int fin) {
        int n1 = medio - inicio + 1;
        int n2 = fin - medio;

        int[] izq = new int[n1];
        int[] der = new int[n2];

        for (int i = 0; i < n1; i++) izq[i] = a[inicio + i];
        for (int j = 0; j < n2; j++) der[j] = a[medio + 1 + j];

        int i = 0, j = 0, k = inicio;

        while (i < n1 && j < n2) {
            if (izq[i] <= der[j]) {
                a[k] = izq[i];
                i++;
            } else {
                a[k] = der[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            a[k] = izq[i];
            i++;
            k++;
        }

        while (j < n2) {
            a[k] = der[j];
            j++;
            k++;
        }
    }

    public static int[] quickSort(int[] arr) {
        int[] a = UtilArreglos.copiar(arr);
        quickSortRec(a, 0, a.length - 1);
        return a;
    }

    private static void quickSortRec(int[] a, int low, int high) {
        if (low < high) {
            int pi = particion(a, low, high);
            quickSortRec(a, low, pi - 1);
            quickSortRec(a, pi + 1, high);
        }
    }

    private static int particion(int[] a, int low, int high) {
        int pivote = a[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (a[j] <= pivote) {
                i++;
                int aux = a[i];
                a[i] = a[j];
                a[j] = aux;
            }
        }

        int aux = a[i + 1];
        a[i + 1] = a[high];
        a[high] = aux;

        return i + 1;
    }
}
