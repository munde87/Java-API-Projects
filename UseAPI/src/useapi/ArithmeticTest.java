
package useapi;
import com.test.Arithmatic;

/**
 *
 * @author Dell
 */
public class ArithmeticTest {
    public static void main(String[] args){
        Arithmatic a = new Arithmatic();
        
        double res = a.addition(20, 10);
        System.out.println("Addition is: " +res);
        
        res = a.subStaraction(200, 100);
        System.out.println("Sub is: " +res);
        
        res = a.multiplication(200, 100);
        System.out.println("mul is: " +res);
        
        
        res = a.division(200, 100);
        System.out.println("div is: " +res);
        
        res = a.modulus(200, 101);
        System.out.println("mod is: " +res);
    }
}
