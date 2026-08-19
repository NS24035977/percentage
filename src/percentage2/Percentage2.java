/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package percentage2;
import java.util.Scanner;

public class Percentage2 {

  
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        
double num1;
double num2;

System.out.println("enter your first number:");
num1 = input.nextDouble();
num2 = input.nextDouble();

computePercent(num1,num2);
computePercent(num1,num2);


       
    }
    public static void computePercent(double first,double second){
        double percent =(first/second)*100;
        System.out.println( first + " is " + percent + " percent of "  + second);
        
        
    }
    
}
