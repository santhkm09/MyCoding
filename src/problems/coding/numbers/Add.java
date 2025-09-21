package problems.coding.numbers;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.util.Scanner;
/**
 *
 * @author santh
 */
public class Add {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the numbers");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int s=0;
        System.out.println("enter the character");
        sc.nextLine();
        char c=sc.nextLine().charAt(0);

        switch(c+1)
        {
            default : System.out.println("invalid input");
            case '+': s=a+b;
                System.out.println(s);

            case '-': s=a-b;
                System.out.println(s);

            case '*': s=a*b;
                System.out.println(s);


        }
    }
}
