
package com.test;

/**
 *This class provides all arithmetic operation like addition subsTraction
 * multiplication division and modulus
 * @author Dell
 */
public class Arithmatic {
    /**
     * return addition of n1 and n2
     * @param n1 is user input one
     * @param n2 is user input two
     * @return the addition of two numbers
     */
    public double addition(double n1, double n2){
        double n3 = n1 + n2;
        return n3;
    }
    
    /**
     *  return subStaraction of n1 and n2
     * @param n1 is user input one
     * @param n2 is user input two
     * @return the subStaraction of two numbers
     */
        public double subStaraction(double n1, double n2){
        double n3 = n1 - n2;
        return n3;
    }
        
        
        
     /**
     *  return multiplication of n1 and n2
     * @param n1 is user input one
     * @param n2 is user input two
     * @return the multiplication of two numbers
     */
        public double multiplication(double n1, double n2){
        double n3 = n1 * n2;
        return n3;
    }
        
        
        
      /**
     *  return division of n1 and n2
     * @param n1 is user input one
     * @param n2 is user input two
     * @return the division of two numbers
     */
        public double division(double n1, double n2){
        double n3 = n1 / n2;
        return n3;
    }
        
        
        
     /**
     *  return modulus of n1 and n2
     * @param n1 is user input one
     * @param n2 is user input two
     * @return the modulus of two numbers
     */
        public double modulus(double n1, double n2){
        double n3 = n1 % n2;
        return n3;
    }
}
