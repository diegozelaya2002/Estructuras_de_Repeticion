/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package paresimpares;
import java.util.Random;
import java.util.Scanner;

/**
    Generar 25 números aleatorios (Se puede usar la clase Random) que estén entre
    el rango de 1 a 10. Se suman todos los números pares en una categoría, los
    impares en otra categoría. Se debe mostrar el total de cada categoría y cuantos
    números fueron pares e impares.
 */
public class ParesImpares {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scan = new Scanner(System.in);
        Random random = new Random();
        
        int numero = 0;
        int pares = 0;
        int totalPares = 0;
        int impares = 0;
        int totalImpares = 0;
        
        System.out.println("\u001b[32m-----------------------------------------\u001b[0m");
        System.out.println("\u001b[32mBIENVENIDO AL GRUPADOR DE PARES E IMPARES\u001b[0m");
        System.out.println("\u001b[32m-----------------------------------------\u001b[0m");
        
        for (int limite = 1; limite <= 25; limite++) {
            
            numero = random.nextInt(1,10);
            System.out.printf("\n%s. [ %s ]",limite,numero);
            
            if (numero == 2 || numero == 4 || numero == 6 || numero == 8 || numero == 10) {
                totalPares += numero;
                pares++;
            } else {
                totalImpares += numero;
                impares++;
            }//if (numero == 2 || numero == 4 || numero == 6 || numero == 8 || numero == 10)
            
        }//for (int limite = 1; limite <= 25; limite++)
        
        System.out.println("\u001b[34m\n----------------------------\u001b[0m");
        System.out.printf("%-25s %7s %n","\u001b[34mNumero de Pares",pares,"\u001b[0m");
        System.out.printf("%-25s %7s %n","\u001b[34mSumatoria Total",totalPares,"\u001b[0m");
        System.out.println("\u001b[34m----------------------------\u001b[0m");
        System.out.printf("%-25s %7s %n","\u001b[34mNumero de Impares",impares,"\u001b[0m");
        System.out.printf("%-25s %7s %n","\u001b[34mSumatoria Total",totalImpares,"\u001b[0m");
        System.out.println("\u001b[34m----------------------------\u001b[0m");
        
    }//Public Static Void
}//Public Class
