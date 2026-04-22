/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package A01;

/**
 *
 * @author tiffa
 */
import java.util.Scanner;
import java.util.InputMismatchException;
public class gestorNumero {
    public Integer leerEntero(){
       Scanner sc = new Scanner(System.in);
       Integer numero = null;
       boolean leidoCorrectamente = false;
       while(!leidoCorrectamente){
           try {
           System.out.println("Introduce un numero: ");
           numero = sc.nextInt();   
           leidoCorrectamente = true;
           } catch (InputMismatchException e){
           System.out.println("Error, numero introducido incorrectamente. Vuele a intentarlo");
           sc.nextLine();   
           }
       }
       return numero;
    }
    public static void main(String [] args){
        gestorNumero g = new gestorNumero();
        Integer resultado = g.leerEntero();
        System.out.println("Introduciste el numero: " + resultado);
    }
}

