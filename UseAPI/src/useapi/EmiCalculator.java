/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package useapi;

/**
 *
 * @author Dell
 */
import com.test.Loan;

class HomeLoan extends Loan{
       @Override
    public double getEmi(double p, double r, double t) {
        double monthlyRate = r / (12 * 100);
        double month = t * 12;
        return (p * monthlyRate * Math.pow(1 + monthlyRate, month)) / (Math.pow(1 + monthlyRate, month) - 1);
    }
}
    

public class EmiCalculator {
    public static void main(String[]args){
        Loan ref = new HomeLoan();
        ref.display(20000, 2.8, 3);
        
        System.out.println("Emi per month is:  "+ ref.getEmi(20000, 2.8, 3));
    }
}
