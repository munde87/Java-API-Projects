
package com.test;

/**
 *class Complex is defined to display the complex numbers and also addition, subsTraction, 
 * multiplication, division of complex numbers
 * @author Dell
 */
public class Complex{
    public int real;
   public  int img;
    
    /**
     * it is a default constructor constructor complex with no parameters
     */
    
    Complex(){
        
    }
    
    /**
     * constructor complex with parameters are r as real and i as imaginary
     * @param r 
     * @param i 
     */
    Complex(int r, int i){
        real = r;
        img = i;
    }
    
    /**
     * it is a display method to display the complex numbers
     */
    
    public void diplay(){
        if(img<0){
            System.out.println(real + "-j" + Math.abs(img));
        }
        else{
           System.out.println(real + "+j" + img);

        }
    }
    
    /**
     * it is a addition method for two complex numbers 
     * @param c is the reference object
     * @return temp as a result
     */
    public Complex addComplex(Complex c){
        Complex temp = new Complex();
        temp.real = real + c.real;
        temp.img = img + c.img;
        return temp;
    }
    
     /**
     * it is a subsTraction method for two complex numbers 
     * @param c is the reference object
     * @return temp as a result
     */
    
        public Complex subComplex(Complex c){
        Complex temp = new Complex();
        temp.real = real - c.real;
        temp.img = img - c.img;
        return temp;
    }
        
        
}