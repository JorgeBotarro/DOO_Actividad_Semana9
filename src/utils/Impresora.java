package utils;

public class Impresora {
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
