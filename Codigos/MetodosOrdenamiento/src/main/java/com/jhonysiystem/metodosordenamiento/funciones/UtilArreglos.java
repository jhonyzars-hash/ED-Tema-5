package com.jhonysiystem.metodosordenamiento.funciones;

public class UtilArreglos {

    public static int[] parsear(String texto) throws NumberFormatException {
        String[] partes = texto.split(",");
        int[] arr = new int[partes.length];

        for (int i = 0; i < partes.length; i++) {
            String t = partes[i].trim();
            arr[i] = Integer.parseInt(t);
        }
        return arr;
    }

    public static String aTexto(int[] arr) {
        if (arr == null || arr.length == 0) return "[]";

        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    public static int[] copiar(int[] arr) {
        int[] copia = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            copia[i] = arr[i];
        }
        return copia;
    }
}
