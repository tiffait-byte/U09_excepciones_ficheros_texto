/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package A03;

/**
 *
 * @author tiffa
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LectorConBuffer {

    public void leerMainConBuffer() {
        // Ruta del archivo
        String ruta = "src/Main.java";

        // Usamos try-with-resources para cerrar los flujos automáticamente
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            
            String linea;
            System.out.println("Contenido de Main.java (Usando BufferedReader)");
            
            // Leemos línea a línea. Cuando readLine() devuelve null, hemos terminado.
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }

        } catch (IOException e) {
            System.out.println("Hubo un problema al leer el archivo: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new LectorConBuffer().leerMainConBuffer();
    }
}