/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectofpoo;

import java.util.Scanner;

/**
 *
 * @author yenni
 */
public class ProyectoFPOO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        System.out.println("Hello World");
        Scanner teclado = new Scanner(System.in);
        System.out.println("Please enter your name");
        String name = teclado.nextLine();
        System.out.println("Hello " + name);
        System.out.println("Ingrese su edad");
        int edad = teclado.nextInt();
        System.out.println("hola" + name + "usted tiene" +  edad);
    }
    
}
