/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ifelsestatementinjava;

/**
 *
 * @author pc
 */
public class IfElseDemo 
{
    public static void main(String[] args)
    {
        int testscore  = 76;
        char grade = 0;
        
        if(testscore >= 90)
        {
            grade = 'A';
        }
        else if(testscore   >= 80)
        {
            grade = 'B';
        }
        else if(testscore   >= 70)
        {
            grade = 'C';
        }
         else if(testscore   >= 60)
        {
            grade = 'D';
        }
        else
         {
             grade = 'F';
         }
        
        System.out.println("Grade = " + grade);
    }
}
