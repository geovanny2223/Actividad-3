import javax.swing.JOptionPane;
public class edutech {
    public static void main(String[] args) {

        int cantidad = 0;

        while (cantidad < 5 || cantidad > 15) {
            String input = JOptionPane.showInputDialog(
                    "¿Cuántos puntajes deseas registrar? (5 - 15)"
            );

            if (input == null) return;

            cantidad = Integer.parseInt(input);
        }

        int[] puntajes = new int[cantidad];

        for (int i = 0; i < cantidad; i++) {
            int p = -1;

            while (p < 0 || p > 100) {
                String dato = JOptionPane.showInputDialog(
                        "Ingresa el puntaje #" + (i + 1) + " (0 - 100)"
                );

                if (dato == null) return;

                p = Integer.parseInt(dato);
            }

            puntajes[i] = p;
        }

        int max = puntajes[0];
        int min = puntajes[0];
        int suma = 0;
        int cantidad90 = 0;

        for (int i = 0; i < cantidad; i++) {
            int p = puntajes[i];

            if (p > max) max = p;
            if (p < min) min = p;

            suma += p;
            if (p >= 90) cantidad90++;
        }

        double promedio = (double) suma / cantidad;

        JOptionPane.showMessageDialog(null,
                "RESULTADOS GENERALES:\n" +
                        "Puntaje más alto: " + max + "\n" +
                        "Puntaje más bajo: " + min + "\n" +
                        "Promedio general: " + promedio + "\n" +
                        "Puntajes mayores o iguales a 90: " + cantidad90
        );

        int opcion = 0;

        while (opcion != 4) {
            String menu = JOptionPane.showInputDialog(
                    "MENÚ:\n" +
                            "1. Ver todos los puntajes\n" +
                            "2. Ver puntajes aprobados (>= 60)\n" +
                            "3. Ver puntajes reprobados (< 60)\n" +
                            "4. Salir\n" +
                            "Elige una opción:"
            );

            if (menu == null) return;

            opcion = Integer.parseInt(menu);
            String salida = "";

            if (opcion == 1) {
                salida = "Todos los puntajes:\n";
                for (int v : puntajes) salida += v + " ";
            }
            else if (opcion == 2) {
                salida = "Puntajes aprobados (>=60):\n";
                for (int v : puntajes) if (v >= 60) salida += v + " ";
            }
            else if (opcion == 3) {
                salida = "Puntajes reprobados (<60):\n";
                for (int v : puntajes) if (v < 60) salida += v + " ";
            }
            else if (opcion == 4) {
                JOptionPane.showMessageDialog(null, "Saliendo del programa...");
                break;
            }
            else {
                salida = "Opción inválida.";
            }

            JOptionPane.showMessageDialog(null, salida);
        }
    }
}

