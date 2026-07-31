package com.example.utils;

import com.example.geometry.Circle;
import com.example.geometry.Rectangle;

public class Calculator {
     public static void main(String[] args) {

         Circle circle = new Circle(5.5);
         Rectangle rect = new Rectangle(10 , 5);

         double circleArea = Math.PI * Math.pow(circle.radius, 2);

         int rectArea = rect.breadth * rect.length;

         System.out.printf("Area of the circle is : %f, Area of the rectangle is : %d", circleArea, rectArea);
    }
}
