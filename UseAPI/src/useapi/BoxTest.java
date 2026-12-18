
package useapi;

/**
 *
 * @author Dell
 */
import com.test.Box;

public class BoxTest {
    public static void main(String[] args){
     Box b1 = new Box();
    System.out.println("Volume of cuboide is: "+b1.getVolume()); 
     
    Box b2 = new Box(20, 10, 30);
    System.out.println("Volume of cuboide is: "+b2.getVolume());  
    
    Box b3 = new Box(20);
    System.out.println("Volume of cuboide is: "+b3.getVolume()); 
  
    Box b4 = new Box(b2);
    System.out.println("Volume of cuboide is: "+b4.getVolume()); 
    
    }
}
