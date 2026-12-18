/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.test;

/**
 * Class Shape represents a basic two-dimensional geometric shape with width and height,
 * serving as a base class for specific shapes to calculate their area.
 * 
 * @author Dell
 */
public class Shape {
    private double width;
    private double height;

    /**
     * Constructs a Shape with the specified width and height.
     * 
     * @param w  the width of the shape
     * @param h the height of the shape
     */
    public Shape(double w, double h) {
        width = w;
        height = h;
    }

    /**
     * Returns the width of the shape.
     * 
     * @return the width
     */
    public double getWidth() {
        return width;
    }

    /**
     * Returns the height of the shape.
     * 
     * @return the height
     */
    public double getHeight() {
        return height;
    }
    
    /**
     * Calculates and returns the area of the shape.
     * Intended to be overridden by subclasses for specific shapes.
     * 
     * @return the default area (0) in the parent class
     */
    public double getArea(){
        System.out.println("in parent class");
        return 0;
    }
    
    
    /**
    * Calculates and returns the area of a triangle.
    *
    * @return the area of the triangle
    */
    public double getTriangleArea() {
    return 0.5 * getWidth() * getHeight();
    }



   /**
   * Calculates and returns the perimeter of a rectangle.
   *
   * @return the perimeter of the rectangle
   */
    public double getPerimeter() {
    return 2 * (getWidth() + getHeight());
    }
}


