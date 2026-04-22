/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package A02;

/**
 *
 * @author tiffa
 */
import java.io.FileReader;
import java.io.IOException;

public class LectorSoloFileReader {

    public void leerArchivoPuro() {
        // Ajusta la ruta según tu proyecto
        String ruta = "src/Main.java";

        // Abrimos el flujo dentro de un try-with-resources
        try (FileReader fr = new FileReader(ruta)) {
            
            int caracter;
            System.out.println("Contenido de Main.java (Lectura carácter a carácter");

            // fr.read() devuelve el valor entero del carácter leído. 
            // Devuelve -1 cuando llega al final del archivo.
            while ((caracter = fr.read()) != -1) {
                // Convertimos el entero a char para mostrarlo correctamente
                System.out.print((char) caracter);
            }

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new LectorSoloFileReader().leerArchivoPuro();
    }
}
