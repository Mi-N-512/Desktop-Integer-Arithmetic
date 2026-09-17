/* Contributor 31 May 2020
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package varvalues;

import javax.swing.*;


public class VarValues {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int num1;
        int num2;
        int num3;
        
        num1 = 7;
        num2 = 15;
        
        String message = "Type in any integer and Enter";
        num3 = Integer.parseInt(JOptionPane.showInputDialog( message ));
        
        System.out.println();
        System.out.println("The first integer is " + num1);
        System.out.println("The second integer is " + num2);
        System.out.println("The third integer is " + num3);
        
        int sum = num1 + num2 + num3;
        
        System.out.println("The sum of the 3 integers is " + sum);
        
        
        int sum2 = num1 * num2 * num3;
        
        System.out.println("The product of the 3 integers is " + sum2);
    }
    
}
