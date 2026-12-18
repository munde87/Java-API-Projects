
package com.test;

/**
 * class Loan is abstract class used to calculate the EMI principal, rate, Time
 * @author Dell
 */
public abstract class Loan {
    /**
     * getEmi is a abstract method used to calculate EMi with different parameters by overriding it in subclass
     * @param p
     * @param r
     * @param t
     * @return 
     */
    public abstract double getEmi(double p, double r, double t);
    
    /**
     * display method used to display principal amount rate and time 
     * @param p
     * @param r
     * @param t 
     */
    public void display(double p, double r, double t){
       System.out.println("Principal amount: "+p);
       System.out.println("rate of intrest: "+r);
       System.out.println("time period: "+t);
    }
    
}
