package Lessons.IfElse;

import javax.swing.*;

public class If1
{
    public static void main(String[]args)
    {
        String input1=JOptionPane.showInputDialog("Please enter a number");
        int i=Integer.parseInt(input1);

        if(i>=0) //headerline of the decision
        {   //start of the if block code // curly bracket optional if only one line of statement
            System.out.println(i + " is an integer above 0");
        }   //end of the if block code

        System.out.println("You have entered a negative integer");
    }
}
