/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package positivonegativo;
import java.util.Scanner;

/**
    Desarrollar un algoritmo que indique si el número ingresado es positivo o
    negativo. Dejará de ejecutarse hasta que se ingrese el valor 0. Deberá de mostrar
    en pantalla cuantos números fueron positivos y cuantos números fueron
    negativos. (Modo Centinela)
 */

public class PositivoNegativo {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scan = new Scanner(System.in);
        
        double numeroIngresado = 0.0;
        int positivos = 0;
        int negativos = 0;
        
        System.out.println("\u001b[32m-----------------------------------------------\u001b[0m");
        System.out.println("\u001b[32mBIENVENIDO AL CONTADOR DE POSITIVOS Y NEGATIVOS\u001b[0m");
        System.out.println("\u001b[32m-----------------------------------------------\u001b[0m");
        
        do { //while (!(numeroIngresado == 0));
            
            System.out.print("\nIngrese un numero Mayor, Menor o Igual a 0: ");
            numeroIngresado = scan.nextDouble();
            
            if (numeroIngresado > 0) {
                positivos++;
                System.out.println("\u001b[34mPOSITIVO\u001b[0m");
            } else if (numeroIngresado < 0) {
                negativos++;
                System.out.println("\u001b[34mNEGATIVO\u001b[0m");
            }//if (numeroIngresado > 0)
            
        } while (!(numeroIngresado == 0));
        
        System.out.println("\u001b[34m\n-----------------------------\u001b[0m");
        System.out.printf("%-15s %10s %n","\u001b[34mNumeros Positivos",positivos,"\u001b[0m");
        System.out.printf("%-15s %10s %n","\u001b[34mNumeros Negativos",negativos,"\u001b[0m");
        System.out.println("\u001b[34m-----------------------------\u001b[0m");
        
    }//Public Static Void
}//Public Class
