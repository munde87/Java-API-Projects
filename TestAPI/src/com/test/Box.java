
package com.test;

/**
 *class Box provides volume for different shape
 * @author Dell
 */
public class Box {
    private double width;
    private double height;
    private double depth;

    
    /**
     * construct shape with no parameters
     */
    public Box() {
    }

    /**
     * construct shape with different parameters
     * @param width
     * @param height
     * @param depth 
     */
    public Box(double width, double height, double depth) {
        this.width = width;
        this.height = height;
        this.depth = depth;
    }
    
    /**
     * construct shape with same parameters
     * @param len 
     */
    public Box(double len){
        width = height = depth = len;
    }
/**
 *  construct shape with existing object 
 * @param ob 
 */

    public Box(Box ob){
        width = ob.width;
        height = ob.height;
        depth = ob.depth;
    }    
    
    /**
     * method for calculating volume of different shapes
     * @return volume
     */
    public double getVolume(){
        double v = width * height * depth;
        return v;
    }
    
    
    
    
}
