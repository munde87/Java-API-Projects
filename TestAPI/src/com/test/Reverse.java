
package com.test;

import java.util.Arrays;

/**
 * Class Reverse provides overloaded methods to reverse an integer,
 * a String, an integer array, and a String array.
 * 
 * @author Dell
 */
public class Reverse {
    
    /**
     * Reverses the digits of the given positive integer and prints the result.
     * 
     * @param num the integer number to be reversed
     */
    public void reverse(int num){
        int rev = 0;
        while(num>0){
            int rem = num%10;
            num = num/10;
            rev = rem + rev * 10;
        }
        System.out.println("The reverse of number is: "+rev);
    }
    
    /**
     * Reverses the characters of the given String and prints the result.
     * 
     * @param str the String to be reversed
     */
    public void reverse(String str){
        String s = "";
        for(int i = str.length()-1; i>=0; i--){
            s =  s + str.charAt(i);
        }
        System.out.println("The reverse of String is: "+s);
    }
    
    /**
     * Reverses the elements of an integer array and prints both the original and reversed arrays.
     * 
     * @param a the integer array to be reversed
     */
    public void reverse(int[] a){
        int[] b = new int[a.length];
        int index = 0;
        for(int i = a.length-1; i>=0; i--){
            b[index++] = a[i];
        }
        System.out.println("Revserse of array "+Arrays.toString(a)+ " is: "+Arrays.toString(b));
    }
    
    /**
     * Prints the elements of a String array in reverse order.
     * 
     * @param a the String array to be printed in reverse
     */
    public void reverse(String[] a){
        for(int i = a.length-1; i>=0; i--){
            System.out.println("the rev is: "+a[i]);
        }
    }
}
