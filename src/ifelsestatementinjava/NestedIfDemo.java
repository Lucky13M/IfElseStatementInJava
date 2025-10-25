/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ifelsestatementinjava;

/**
 *
 * @author pc
 */
public class NestedIfDemo 
{
    public static void main(String[] args)
    {
        int i = 50;
        
        if(i == 50)
        {
            System.out.println("i is 50");
            
            if(i < 75)
            {
                System.out.println("i is smaller than 75");
            }
            
            if(i < 55)
            {
                System.out.println("i is also smaller than 55");
            }
        }
    }
}
