/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cajerosupermercado;
import java.util.Scanner;

/**
    Recrear el cajero de un supermercado, es decir por cada producto que se pase
    por el lente óptico, se vaya sumando y mostrando el monto subtotal que
    tentativamente se tiene que pagar. Repetir hasta que ya no haya productos (10 en
    total) en la cinta transportada. Deberá mostrar el Subtotal, ISV, Total.
 */

public class CajeroSupermercado {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scan = new Scanner(System.in);
        
        int cantidadProd = 0;
        int limiteProd = 0;
        double precioProd = 0.0;
        double subtotal = 0.0;
        double isv = 0.0;
        double total = 0.0;
        
        System.out.println("\u001b[32m-------------------------------------\u001b[0m");
        System.out.println("\u001b[32mBIENVENIDO AL CAJERO DEL SUPERMERCADO\u001b[0m");
        System.out.println("\u001b[32m-------------------------------------\u001b[0m");
        
        while (!(limiteProd >= 1 && limiteProd <= 10)) {
            System.out.print("\nCuantos Productos Desea Ingresar [ 1 - 10 ] ");
            limiteProd = scan.nextInt();
            
            if (limiteProd < 1 || limiteProd > 10) {
                System.out.println("\u001b[31mEL NUMERO INGRESADO ES INVALIDO\u001b[0m");
            }//if (limiteProd >= 1 && limiteProd <= 10)
        }//while (limiteProd >= 1 && limiteProd <= 10)
            
        while (cantidadProd < limiteProd) {
            
            cantidadProd++;
            
            System.out.print("\n\nIngrese el Precio del Producto: ");
            precioProd = scan.nextDouble();
            
            subtotal += precioProd;
            
            System.out.println("\u001b[34m--------------------\u001b[0m");
            System.out.printf("%-10s %10.2f %n","\u001b[34mSubTotal",subtotal,"\u001b[0m");
            System.out.println("\u001b[34m--------------------\u001b[0m");
            
            System.out.printf("Cantidad de Productos: %s / %s",cantidadProd,limiteProd);
            
            if (cantidadProd >= limiteProd) {
                System.out.println("\nLIMITE ALCANZADO");
            }//if (cantidadProd >= limiteProd)
            
        }//while (cantidadProd < limiteProd)
        
        isv = subtotal * 0.15;
        total = subtotal + isv;
        
        System.out.println("\u001b[34m\n----------------------\u001b[0m");
        System.out.printf("%-15s %10.2f %n","\u001b[34mSubTotal",subtotal,"\u001b[0m");
        System.out.printf("%-15s %10.2f %n","\u001b[34mISV",isv,"\u001b[0m");
        System.out.printf("%-15s %10.2f %n","\u001b[34mTotal",total,"\u001b[0m");
        System.out.println("\u001b[34m----------------------\u001b[0m");
        
    }//Public Static Void
}//Public Class
