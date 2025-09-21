package problems.coding.leetcode.strings;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */


/**
 *
 * @author santh
 */
public class String_problem {
    public static void main(String args[]){
        String name="santhosh";
        String name2="rohit";
        if(name==name2)
            System.out.println("true");
        else
            System.out.println("false");

        String name3=new String("santhosh");

        System.out.print(name.equals(name2));

    }
}