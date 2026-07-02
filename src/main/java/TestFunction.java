import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class TestFunction {

    public static void main(String[] args) {

        int pruebas = 0;
        int exitosas = 0;
        int fallidas = 0;
        int linea = 0;

        try {

            File archivo = new File("src/main/resources/Pruebas2.txt");
            Scanner lector = new Scanner(archivo);
            while (lector.hasNextLine()) {

                String entrada = lector.nextLine();

                if (entrada.trim().isEmpty()) {
                    continue;
                }

                if (!lector.hasNextLine()) {
                    break;
                }

                String esperado = lector.nextLine();
                linea++;

                pruebas++;

                String obtenido = LimpiaTexto.limpiarTexto(entrada);

                if (obtenido.equals(esperado)) {

                    exitosas++;
                    System.out.println("Prueba " + pruebas + ": Paso");

                } else {

                    fallidas++;

                    System.out.println("Prueba " + pruebas + ": Falló");
                    System.out.println("Entrada   : " + entrada);
                    System.out.println("Esperado  : " + esperado);
                    System.out.println("Obtenido  : " + obtenido);
                    System.out.println();
                }
            }

            lector.close();

            double porcentaje = 0;

            if (pruebas > 0) {
                porcentaje = (double) exitosas / pruebas * 100;
            }

            System.out.println("\n----------------------------------");
            System.out.println("Pruebas ejecutadas: " + pruebas);
            System.out.println("Pruebas exitosas: " + exitosas);
            System.out.println("Pruebas fallidas: " + fallidas);
            System.out.println("Última línea procesada: " + linea);
            System.out.printf("Porcentaje de éxito: %.2f%%\n", porcentaje);

        } catch (FileNotFoundException e) {

            System.out.println("Error: No se encontró el archivo pruebas.txt");
        }
    }
}