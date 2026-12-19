package utils;

/** Proporciona utilidades para dar formato a salidas jerárquicas. */
public class Impresora {
    /** Genera el prefijo gráfico de una rama según su posición. */
    public static String rama(int indentacion, int i, int n) {
        String datos = "";

        if (indentacion >= 0) {
            datos += "│  ".repeat(indentacion);
        }

        if (i == n) {
            datos += "└────>";
        } else {
            if (i == 0) {
                datos += "├──┬─>";
            } else {
                datos += "├────>";
            }
        }

        return datos;
    }
}
