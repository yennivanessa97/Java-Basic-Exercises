/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package operators;

import java.util.Scanner;

/**
 *
 * @author yenni
 */
public class Operators {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Scanner : Allow that the client insert a date 
        
        Scanner calculator = new Scanner(System.in);
        
        int num1,num2, addition;
        
        System.out.println("Insert the first number");
        
        num1 = calculator.nextInt();
        
        System.out.println("Insert the second number");
        
        num2 = calculator.nextInt();
        
        addition = num1 + num2;
        
        System.out.println("The result is : " + addition);
        
    }
    
}
