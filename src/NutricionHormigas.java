
public class NutricionHormigas {

    private static final String[] estados = {
        "L", "H", "S", "Z", "O", "G", "R","SS", "ZS", "OS", "GS", "RS", "M"
    };

    private static final String[] alfabeto = {
        "p", "c", "h", "i", "n","py", "cy", "hx", "ix", "nx", ""
    };

    private static final String matriz[][] = {

        //p    c    h    i    n    py   cy   hx   ix   nx   ""
        {"H", "M", "M", "M", "M", "M", "M", "M", "M", "M", "M"}, // L
        {"S", "Z", "O", "G", "R", "M", "M", "M", "M", "M", "M"}, // H
        {"S", "M", "M", "M", "M", "SS","M", "M", "M", "M", "M"}, // S
        {"M", "Z", "M", "M", "M", "M", "ZS","M", "M", "M", "M"}, // Z
        {"M", "M", "O", "M", "M", "M", "M", "OS","M", "M", "M"}, // O
        {"M", "M", "M", "G", "M", "M", "M", "M", "GS","M", "M"}, // G
        {"M", "M", "M", "M", "R", "M", "M", "M", "M", "RS","M"}, // R
        {"S", "M", "M", "M", "M", "SS","M", "M", "M", "M", "M"}, // SS
        {"M", "Z", "M", "M", "M", "M", "ZS","M", "M", "M", "M"}, // ZS
        {"M", "M", "O", "M", "M", "M", "M", "OS","M", "M", "M"}, // OS
        {"M", "M", "M", "G", "M", "M", "M", "M", "GS","M", "M"}, // GS
        {"M", "M", "M", "M", "R", "M", "M", "M", "M", "RS","M"}, // RS
        {"M", "M", "M", "M", "M", "M", "M", "M", "M", "M", "M"}  // M
    };

    public void iniciarNutricion() {

        java.util.Scanner scanner = new java.util.Scanner(System.in);

        String estado = "L";

        System.out.println("La hormiga nace en estado: " + estado);

        while (!estado.equals("M")) {

            System.out.print("\nIngresa la comida: (tipos de comida: p, c, h, i, n, py, cy, hx, ix, nx) ");
            String comida = scanner.nextLine().trim();

            int fila = obtenerFila(estado);
            int columna = obtenerColumna(comida);

            if (fila == -1 || columna == -1) {

                estado = "M";

            } else {

                estado = matriz[fila][columna];
            }

            if (estado.equals("M")) {

                System.out.println("La hormiga ha muerto.");

            } else {

                System.out.println("Nuevo estado: " + estado);
            }
        }

        System.out.println("\n--- Fin del experimento ---");
    }

    private int obtenerFila(String estado) {

        for (int i = 0; i < estados.length; i++) {

            if (estados[i].equals(estado)) {
                return i;
            }
        }

        return -1;
    }

    private int obtenerColumna(String entrada) {

        for (int i = 0; i < alfabeto.length; i++) {

            if (alfabeto[i].equals(entrada)) {
                return i;
            }
        }

        return -1;
    }
}
